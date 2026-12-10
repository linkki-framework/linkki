/*
 * Copyright Faktor Zehn GmbH.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except
 * in compliance with the License. You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under the License
 * is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express
 * or implied. See the License for the specific language governing permissions and limitations under
 * the License.
 */

package org.linkki.core.ui.table.aspects;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

import org.linkki.core.binding.descriptor.aspect.base.CompositeAspectDefinition;
import org.linkki.core.binding.dispatcher.PropertyDispatcher;
import org.linkki.core.binding.wrapper.ComponentWrapper;
import org.linkki.core.binding.wrapper.WrapperType;
import org.linkki.util.handler.Handler;

import com.vaadin.flow.component.grid.Grid.SelectionMode;

/**
 * A {@link GridSelectionAspectDefinition} for a grid that is not bound using a column based
 * wrapper.
 * <p>
 * {@link GridSelectionAspectDefinition#supports(WrapperType)} only accepts column based wrappers.
 * For any other wrapper, {@link CompositeAspectDefinition} filters the selection aspect out, and the
 * selection would silently not work. This class supports every wrapper.
 * <p>
 * It rejects items of type {@link CompletableFuture} as soon as the grid is bound: the selection of
 * the PMO is shown in the grid with every UI update, which does not work if the items are set later.
 * Without this check, the selection would be lost without any hint.
 */
public class NoColumnWrapperSelectionAspectDefinition extends GridSelectionAspectDefinition {

    private final SelectionMode selectionMode;

    public NoColumnWrapperSelectionAspectDefinition(SelectionMode selectionMode) {
        super(false, selectionMode);
        this.selectionMode = selectionMode;
    }

    @Override
    public void initModelUpdate(PropertyDispatcher propertyDispatcher,
            ComponentWrapper componentWrapper,
            Handler modelChanged) {
        // without a property, there is no value that could be a future
        if (selectionMode != SelectionMode.NONE && !propertyDispatcher.getProperty().isEmpty()
                && CompletableFuture.class.isAssignableFrom(propertyDispatcher.getValueClass())) {
            throw new IllegalStateException(
                    ("The selection mode %s is not yet supported for items of type CompletableFuture: %s#%s")
                            .formatted(selectionMode,
                                       Optional.ofNullable(propertyDispatcher.getBoundObject())
                                               .map(Object::getClass)
                                               .map(Class::getName)
                                               .orElse("null"),
                                       propertyDispatcher.getProperty()));
        }
        super.initModelUpdate(propertyDispatcher, componentWrapper, modelChanged);
    }

    @Override
    public boolean supports(WrapperType type) {
        return true;
    }
}
