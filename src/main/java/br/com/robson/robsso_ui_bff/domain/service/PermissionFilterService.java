package br.com.robson.robsso_ui_bff.domain.service;

import br.com.robson.robsso_ui_bff.domain.model.*;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@Service
public class PermissionFilterService {

    public List<ModuleSchema> filterModules(List<ModuleSchema> modules, Set<String> permissions) {
        if (modules == null) {
            return Collections.emptyList();
        }
        return modules.stream()
                .filter(module -> hasAccess(module.getRequiredAny(), module.getRequiredAll(), permissions))
                .map(module -> module.toBuilder()
                        .pages(filterPages(module.getPages(), permissions))
                        .build())
                .collect(Collectors.toList());
    }

    public ModuleSchema filterModule(ModuleSchema module, Set<String> permissions) {
        if (module == null) {
            return null;
        }
        if (!hasAccess(module.getRequiredAny(), module.getRequiredAll(), permissions)) {
            return null;
        }
        return module.toBuilder()
                .pages(filterPages(module.getPages(), permissions))
                .build();
    }

    private List<PageSchema> filterPages(List<PageSchema> pages, Set<String> permissions) {
        if (pages == null) {
            return Collections.emptyList();
        }
        return pages.stream()
                .filter(page -> hasAccess(page.getRequiredAny(), page.getRequiredAll(), permissions))
                .map(page -> page.toBuilder()
                .tiles(filterBy(page.getTiles(), permissions, tile -> tileAccess(tile, permissions)))
                        .grid(filterGrid(page.getGrid(), permissions))
                        .forms(filterForms(page.getForms(), permissions))
                        .build())
                .collect(Collectors.toList());
    }

    private GridSchema filterGrid(GridSchema grid, Set<String> permissions) {
        if (grid == null) {
            return null;
        }
        return grid.toBuilder()
            .actions(filterBy(grid.getActions(), permissions, action -> gridActionAccess(action, permissions)))
            .topBar(filterBy(grid.getTopBar(), permissions, action -> topBarActionAccess(action, permissions)))
                .build();
    }

    private FormSchema filterForms(FormSchema forms, Set<String> permissions) {
        if (forms == null) {
            return null;
        }
        return forms.toBuilder()
            .assignments(filterBy(forms.getAssignments(), permissions, assignment -> assignmentAccess(assignment, permissions)))
                .build();
    }

    private <T> List<T> filterBy(List<T> items, Set<String> permissions, Predicate<T> access) {
        if (items == null) {
            return Collections.emptyList();
        }
        return items.stream().filter(access).collect(Collectors.toList());
    }

    private static boolean tileAccess(TileSchema tile, Set<String> permissions) {
        return hasAccess(tile.getRequiredAny(), tile.getRequiredAll(), permissions);
    }

    private static boolean gridActionAccess(GridActionSchema action, Set<String> permissions) {
        return hasAccess(action.getRequiredAny(), action.getRequiredAll(), permissions);
    }

    private static boolean topBarActionAccess(TopBarActionSchema action, Set<String> permissions) {
        return hasAccess(action.getRequiredAny(), action.getRequiredAll(), permissions);
    }

    private static boolean assignmentAccess(AssignmentSchema assignment, Set<String> permissions) {
        return hasAccess(assignment.getRequiredAny(), assignment.getRequiredAll(), permissions);
    }

    private static boolean hasAccess(List<String> requiredAny, List<String> requiredAll, Set<String> permissions) {
        if (requiredAny != null && !requiredAny.isEmpty()) {
            boolean anyMatch = requiredAny.stream().anyMatch(permissions::contains);
            if (!anyMatch) {
                return false;
            }
        }
        if (requiredAll != null && !requiredAll.isEmpty()) {
            boolean allMatch = requiredAll.stream().allMatch(permissions::contains);
            if (!allMatch) {
                return false;
            }
        }
        return true;
    }
}
