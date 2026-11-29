package com.kelompok4.jelmbo_jelajahmeulaboh.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.kelompok4.jelmbo_jelajahmeulaboh.R
import com.kelompok4.jelmbo_jelajahmeulaboh.domain.model.Destination

@Composable
fun PlanDialog(
    availableDestinations: List<Destination>,
    initialDestinationId: String = "",
    initialVisitDate: String = "",
    initialNotes: String = "",
    isEditing: Boolean = false,
    onDismissRequest: () -> Unit,
    onConfirm: (destinationId: String, visitDate: String, notes: String) -> Unit
) {
    var selectedDestinationId by remember {
        mutableStateOf(
            if (initialDestinationId.isNotEmpty()) initialDestinationId
            else availableDestinations.firstOrNull()?.id ?: ""
        )
    }
    var visitDate by remember { mutableStateOf(initialVisitDate) }
    var notes by remember { mutableStateOf(initialNotes) }
    var errorMessageResId by remember { mutableStateOf<Int?>(null) }
    var dropdownExpanded by remember { mutableStateOf(false) }

    val selectedDestinationName = availableDestinations.find { it.id == selectedDestinationId }?.name ?: ""

    AlertDialog(
        onDismissRequest = onDismissRequest,
        title = {
            Text(
                text = stringResource(
                    id = if (isEditing) R.string.plan_dialog_edit_title else R.string.plan_dialog_add_title
                )
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                if (errorMessageResId != null) {
                    Text(
                        text = stringResource(id = errorMessageResId!!),
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }

                // Destination Selector
                Text(
                    text = stringResource(id = R.string.plan_select_destination),
                    style = MaterialTheme.typography.labelMedium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Box {
                    OutlinedTextField(
                        value = selectedDestinationName,
                        onValueChange = { },
                        readOnly = true,
                        trailingIcon = {
                            Icon(
                                imageVector = Icons.Default.ArrowDropDown,
                                contentDescription = null,
                                modifier = Modifier.clickable { dropdownExpanded = !dropdownExpanded }
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .clickable { dropdownExpanded = true }
                    )
                    DropdownMenu(
                        expanded = dropdownExpanded,
                        onDismissRequest = { dropdownExpanded = false }
                    ) {
                        availableDestinations.forEach { dest ->
                            DropdownMenuItem(
                                text = { Text(dest.name) },
                                onClick = {
                                    selectedDestinationId = dest.id
                                    dropdownExpanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Visit Date Input
                OutlinedTextField(
                    value = visitDate,
                    onValueChange = {
                        visitDate = it
                        errorMessageResId = null
                    },
                    label = { Text(stringResource(id = R.string.plan_visit_date_label)) },
                    placeholder = { Text(stringResource(id = R.string.plan_date_placeholder)) },
                    trailingIcon = {
                        Icon(imageVector = Icons.Default.CalendarToday, contentDescription = null)
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Notes Input
                OutlinedTextField(
                    value = notes,
                    onValueChange = {
                        notes = it
                        errorMessageResId = null
                    },
                    label = { Text(stringResource(id = R.string.plan_notes_label)) },
                    placeholder = { Text(stringResource(id = R.string.plan_notes_placeholder)) },
                    maxLines = 3,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (selectedDestinationId.isBlank() || visitDate.isBlank() || notes.isBlank()) {
                        errorMessageResId = R.string.plan_error_empty
                    } else {
                        onConfirm(selectedDestinationId, visitDate.trim(), notes.trim())
                    }
                }
            ) {
                Text(stringResource(id = R.string.btn_save))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismissRequest) {
                Text(stringResource(id = R.string.btn_cancel))
            }
        }
    )
}
