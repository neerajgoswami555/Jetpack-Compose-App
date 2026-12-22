package com.soft.jetpackcompose

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.BorderColor
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.FormatBold
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.DevicesFold
import androidx.compose.material.icons.filled.DashboardCustomize
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.PanTool
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.ViewCarousel
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.QuestionAnswer
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Sell
import androidx.compose.material.icons.filled.SmartButton
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.Straighten
import androidx.compose.material.icons.filled.TableRows
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material.icons.filled.TextFields
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.ViewColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.soft.jetpackcompose.R
import com.soft.jetpackcompose.jetpack_compose.basics.buttons.ButtonStyleExample
import com.soft.jetpackcompose.jetpack_compose.basics.buttons.ButtonTypesExample
import com.soft.jetpackcompose.jetpack_compose.basics.buttons.ButtonWithIconExample
import com.soft.jetpackcompose.jetpack_compose.basics.buttons.FabExample
import com.soft.jetpackcompose.jetpack_compose.basics.image.ContentScaleExample
import com.soft.jetpackcompose.jetpack_compose.basics.image.ImageShapeExample
import com.soft.jetpackcompose.jetpack_compose.basics.image.NetworkImageExample
import com.soft.jetpackcompose.jetpack_compose.basics.progress.CircularProgressExample
import com.soft.jetpackcompose.jetpack_compose.basics.progress.DownloadProgressExample
import com.soft.jetpackcompose.jetpack_compose.basics.progress.LinearProgressExample
import com.soft.jetpackcompose.jetpack_compose.basics.chips.BadgeExample
import com.soft.jetpackcompose.jetpack_compose.basics.chips.ChipTypesExample
import com.soft.jetpackcompose.jetpack_compose.basics.chips.FilterChipGroupExample
import com.soft.jetpackcompose.jetpack_compose.basics.dialogs.AlertDialogExample
import com.soft.jetpackcompose.jetpack_compose.basics.dialogs.CustomDialogExample
import com.soft.jetpackcompose.jetpack_compose.basics.dialogs.DatePickerDialogExample
import com.soft.jetpackcompose.jetpack_compose.basics.dialogs.SingleChoiceDialogExample
import com.soft.jetpackcompose.jetpack_compose.lists.lazylists.LazyColumnExample
import com.soft.jetpackcompose.jetpack_compose.lists.lazylists.LazyGridExample
import com.soft.jetpackcompose.jetpack_compose.lists.lazylists.LazyRowExample
import com.soft.jetpackcompose.jetpack_compose.lists.lazylists.StickyHeaderExample
import com.soft.jetpackcompose.jetpack_compose.animation.basicanimations.AnimateAsStateExample
import com.soft.jetpackcompose.jetpack_compose.animation.basicanimations.AnimatedVisibilityExample
import com.soft.jetpackcompose.jetpack_compose.animation.basicanimations.CrossfadeExample
import com.soft.jetpackcompose.jetpack_compose.animation.basicanimations.ExpandableCardExample
import com.soft.jetpackcompose.jetpack_compose.animation.basicanimations.InfiniteTransitionExample
import com.soft.jetpackcompose.jetpack_compose.navigation.navigationbasics.BasicNavigationExample
import com.soft.jetpackcompose.jetpack_compose.navigation.navigationbasics.BottomNavigationExample
import com.soft.jetpackcompose.jetpack_compose.navigation.navigationbasics.NavArgumentsExample
import com.soft.jetpackcompose.jetpack_compose.navigation.navigationbasics.NavigationDrawerExample
import com.soft.jetpackcompose.jetpack_compose.statemanagement.viewmodelbasics.CounterViewModelExample
import com.soft.jetpackcompose.jetpack_compose.statemanagement.viewmodelbasics.StateHoistingExample
import com.soft.jetpackcompose.jetpack_compose.statemanagement.viewmodelbasics.TodoViewModelExample
import com.soft.jetpackcompose.jetpack_compose.statemanagement.viewmodelbasics.UiStateExample
import com.soft.jetpackcompose.jetpack_compose.sideeffects.effectsbasics.CoroutineScopeExample
import com.soft.jetpackcompose.jetpack_compose.sideeffects.effectsbasics.DerivedStateExample
import com.soft.jetpackcompose.jetpack_compose.sideeffects.effectsbasics.DisposableEffectExample
import com.soft.jetpackcompose.jetpack_compose.sideeffects.effectsbasics.LaunchedEffectExample
import com.soft.jetpackcompose.jetpack_compose.theming.themebasics.ColorRolesExample
import com.soft.jetpackcompose.jetpack_compose.theming.themebasics.ShapesThemeExample
import com.soft.jetpackcompose.jetpack_compose.theming.themebasics.ThemeSwitcherExample
import com.soft.jetpackcompose.jetpack_compose.theming.themebasics.TypographyThemeExample
import com.soft.jetpackcompose.jetpack_compose.gestures.gesturebasics.ClickGesturesExample
import com.soft.jetpackcompose.jetpack_compose.gestures.gesturebasics.DragExample
import com.soft.jetpackcompose.jetpack_compose.gestures.gesturebasics.SwipeToDismissExample
import com.soft.jetpackcompose.jetpack_compose.gestures.gesturebasics.ZoomRotateExample
import com.soft.jetpackcompose.jetpack_compose.canvas.canvasdrawing.CanvasShapesExample
import com.soft.jetpackcompose.jetpack_compose.canvas.canvasdrawing.CanvasPathExample
import com.soft.jetpackcompose.jetpack_compose.canvas.canvasdrawing.CanvasClockExample
import com.soft.jetpackcompose.jetpack_compose.canvas.canvasdrawing.DrawingPadExample
import com.soft.jetpackcompose.jetpack_compose.pager.pagerbasics.PagerBasicsExample
import com.soft.jetpackcompose.jetpack_compose.pager.pagerbasics.PagerTabsExample
import com.soft.jetpackcompose.jetpack_compose.pager.pagerbasics.OnboardingPagerExample
import com.soft.jetpackcompose.jetpack_compose.pager.pagerbasics.CarouselPagerExample
import com.soft.jetpackcompose.jetpack_compose.testing.testingbasics.LoginFormExample
import com.soft.jetpackcompose.jetpack_compose.testing.testingbasics.CounterTestExample
import com.soft.jetpackcompose.jetpack_compose.testing.testingbasics.ListTestExample
import com.soft.jetpackcompose.jetpack_compose.testing.testingbasics.TestCodeExample
import com.soft.jetpackcompose.jetpack_compose.adaptive.adaptivebasics.AdaptiveGridExample
import com.soft.jetpackcompose.jetpack_compose.adaptive.adaptivebasics.BoxWithConstraintsExample
import com.soft.jetpackcompose.jetpack_compose.adaptive.adaptivebasics.ListDetailExample
import com.soft.jetpackcompose.jetpack_compose.adaptive.adaptivebasics.WindowSizeExample
import com.soft.jetpackcompose.jetpack_compose.customlayouts.customlayoutbasics.CustomLayoutExample
import com.soft.jetpackcompose.jetpack_compose.customlayouts.customlayoutbasics.CustomModifierExample
import com.soft.jetpackcompose.jetpack_compose.customlayouts.customlayoutbasics.FlowRowExample
import com.soft.jetpackcompose.jetpack_compose.customlayouts.customlayoutbasics.IntrinsicSizeExample
import com.soft.jetpackcompose.jetpack_compose.refreshsearch.refreshsearchbasics.LoadMoreExample
import com.soft.jetpackcompose.jetpack_compose.refreshsearch.refreshsearchbasics.PullToRefreshExample
import com.soft.jetpackcompose.jetpack_compose.refreshsearch.refreshsearchbasics.ScreenStatesExample
import com.soft.jetpackcompose.jetpack_compose.refreshsearch.refreshsearchbasics.SearchFilterExample
import com.soft.jetpackcompose.jetpack_compose.performance.performancebasics.DeferredReadExample
import com.soft.jetpackcompose.jetpack_compose.performance.performancebasics.KeyedListExample
import com.soft.jetpackcompose.jetpack_compose.performance.performancebasics.RecompositionCountExample
import com.soft.jetpackcompose.jetpack_compose.performance.performancebasics.RememberExpensiveExample
import com.soft.jetpackcompose.jetpack_compose.canvas.canvasanimation.BouncingBallExample
import com.soft.jetpackcompose.jetpack_compose.canvas.canvasanimation.ParticlesExample
import com.soft.jetpackcompose.jetpack_compose.canvas.canvasanimation.ProgressRingExample
import com.soft.jetpackcompose.jetpack_compose.canvas.canvasanimation.SpinningLoaderExample
import com.soft.jetpackcompose.jetpack_compose.forms.formbasics.FormLoginExample
import com.soft.jetpackcompose.jetpack_compose.forms.formbasics.FormRegistrationExample
import com.soft.jetpackcompose.jetpack_compose.forms.formbasics.PasswordStrengthExample
import com.soft.jetpackcompose.jetpack_compose.forms.formbasics.TouchedFieldsExample
import com.soft.jetpackcompose.jetpack_compose.sheetsmenus.sheetsmenusbasics.BottomSheetExample
import com.soft.jetpackcompose.jetpack_compose.sheetsmenus.sheetsmenusbasics.DropdownMenuExample
import com.soft.jetpackcompose.jetpack_compose.sheetsmenus.sheetsmenusbasics.LongPressMenuExample
import com.soft.jetpackcompose.jetpack_compose.sheetsmenus.sheetsmenusbasics.SelectFieldExample
import com.soft.jetpackcompose.jetpack_compose.basics.buttons.ButtonExample
import com.soft.jetpackcompose.jetpack_compose.basics.buttons.IconButtonExample
import com.soft.jetpackcompose.jetpack_compose.basics.buttons.LoginScreen
import com.soft.jetpackcompose.jetpack_compose.basics.buttons.TextButtonExample
import com.soft.jetpackcompose.jetpack_compose.basics.icon.IConExample
import com.soft.jetpackcompose.jetpack_compose.basics.image.ImageExample
import com.soft.jetpackcompose.jetpack_compose.basics.textfield.P3_TextFieldOutLineExample
import com.soft.jetpackcompose.jetpack_compose.basics.selection.CheckboxExample
import com.soft.jetpackcompose.jetpack_compose.basics.selection.RadioButtonExample
import com.soft.jetpackcompose.jetpack_compose.basics.selection.SliderExample
import com.soft.jetpackcompose.jetpack_compose.basics.selection.SwitchExample
import com.soft.jetpackcompose.jetpack_compose.basics.text.AnnotatedStringExample
import com.soft.jetpackcompose.jetpack_compose.basics.text.TextOverflowExample
import com.soft.jetpackcompose.jetpack_compose.basics.text.TextStyleExample
import com.soft.jetpackcompose.jetpack_compose.basics.text.TypographyExample
import com.soft.jetpackcompose.jetpack_compose.basics.textfield.ErrorStateExample
import com.soft.jetpackcompose.jetpack_compose.basics.textfield.IconTextFieldExample
import com.soft.jetpackcompose.jetpack_compose.basics.textfield.KeyboardOptionsExample
import com.soft.jetpackcompose.jetpack_compose.basics.textfield.PasswordFieldExample
import com.soft.jetpackcompose.jetpack_compose.basics.spacingmodifiers.ClickableBorderExample
import com.soft.jetpackcompose.jetpack_compose.basics.spacingmodifiers.DividerExample
import com.soft.jetpackcompose.jetpack_compose.basics.spacingmodifiers.SpacerExample
import com.soft.jetpackcompose.jetpack_compose.basics.spacingmodifiers.WeightExample
import com.soft.jetpackcompose.jetpack_compose.basics.state.CounterExample
import com.soft.jetpackcompose.jetpack_compose.basics.state.RememberSaveableExample
import com.soft.jetpackcompose.jetpack_compose.basics.state.ToggleExample
import com.soft.jetpackcompose.jetpack_compose.basics.text.Greeting
import com.soft.jetpackcompose.jetpack_compose.basics.text.TextExample1
import com.soft.jetpackcompose.jetpack_compose.basics.text.TextExampleParameter
import com.soft.jetpackcompose.jetpack_compose.basics.textfield.P2_TextFieldExample
import com.soft.jetpackcompose.jetpack_compose.basics.textfield.TextFieldExample2
import com.soft.jetpackcompose.jetpack_compose.components.card.*
import com.soft.jetpackcompose.jetpack_compose.feedback.toastsnackbar.*
import com.soft.jetpackcompose.jetpack_compose.screens.scaffold.P13_Scaffold_Demo
import com.soft.jetpackcompose.jetpack_compose.screens.scaffold.P14_Scaffold_Demo2

private const val MENU_ROUTE = "menu"

// Folder (inside the app's assets) that holds the practice .kt files
private const val SOURCE_DIR = "com/soft/jetpackcompose/jetpack_compose/"

/** One example inside a topic. [file] is its .kt file, relative to the c0_jetpack_compose package folder. */
private class Example(val name: String, val file: String, val content: @Composable () -> Unit)

/** One topic. It matches a package folder in the project, and its examples are numbered in the app. */
private class Group(
    val section: String, // heading on the home page that the group sits under
    val title: String,
    val folder: String,
    val icon: ImageVector,
    val examples: List<Example>
)

// To add a practice screen: create the file in the group's folder, then add an Example here.
private val groups = listOf(
    Group("Basics", "TextExamples", "text/", Icons.Filled.TextFields, listOf(
        Example("TextExample1", "basics/text/TextExample1.kt") { TextExample1() },
        Example("TextExample2", "basics/text/TextExample2.kt") { Greeting("Android") },
        Example("TextWithParameter", "basics/text/TextExampleWithParameter.kt") { TextExampleParameter("Neeraj") },
        Example("TextStyleExample", "basics/text/TextStyleExample.kt") { TextStyleExample() },
        Example("TextOverflowExample", "basics/text/TextOverflowExample.kt") { TextOverflowExample() },
        Example("AnnotatedStringExample", "basics/text/AnnotatedStringExample.kt") { AnnotatedStringExample() },
        Example("TypographyExample", "basics/text/TypographyExample.kt") { TypographyExample() }
    )),
    Group("Basics", "TextFieldExamples", "textfield/", Icons.Filled.Edit, listOf(
        Example("TextFieldExample", "basics/textfield/TextFieldExample.kt") { P2_TextFieldExample() },
        Example("TextFieldExample2", "basics/textfield/TextFieldExample2.kt") { TextFieldExample2() },
        Example("TextFieldOutLineExample", "basics/textfield/TextFieldOutLineExample.kt") { P3_TextFieldOutLineExample() },
        Example("PasswordFieldExample", "basics/textfield/PasswordFieldExample.kt") { PasswordFieldExample() },
        Example("KeyboardOptionsExample", "basics/textfield/KeyboardOptionsExample.kt") { KeyboardOptionsExample() },
        Example("IconTextFieldExample", "basics/textfield/IconTextFieldExample.kt") { IconTextFieldExample() },
        Example("ErrorStateExample", "basics/textfield/ErrorStateExample.kt") { ErrorStateExample() }
    )),
    Group("Basics", "ImageExamples", "image/", Icons.Filled.Image, listOf(
        Example("ImageExample", "basics/image/ImageExample.kt") { ImageExample() },
        Example("ContentScaleExample", "basics/image/ContentScaleExample.kt") { ContentScaleExample() },
        Example("ImageShapeExample", "basics/image/ImageShapeExample.kt") { ImageShapeExample() },
        Example("NetworkImageExample", "basics/image/NetworkImageExample.kt") { NetworkImageExample() }
    )),
    Group("Basics", "Icon", "icon/", Icons.Filled.Star, listOf(
        Example("IconExample", "basics/icon/IconExample.kt") { IConExample() }
    )),
    Group("Basics", "ButtonExamples", "buttons/", Icons.Filled.SmartButton, listOf(
        Example("ButtonExample", "basics/buttons/ButtonExample.kt") { ButtonExample() },
        Example("LoginScreen", "basics/buttons/LoginScreen.kt") { LoginScreen() },
        Example("TextButtonExample", "basics/buttons/TextButtonExample.kt") { TextButtonExample() },
        Example("IconButtonExample", "basics/buttons/IconButtonExample.kt") { IconButtonExample() },
        Example("ButtonTypesExample", "basics/buttons/ButtonTypesExample.kt") { ButtonTypesExample() },
        Example("ButtonWithIconExample", "basics/buttons/ButtonWithIconExample.kt") { ButtonWithIconExample() },
        Example("FabExample", "basics/buttons/FabExample.kt") { FabExample() },
        Example("ButtonStyleExample", "basics/buttons/ButtonStyleExample.kt") { ButtonStyleExample() }
    )),
    Group("Basics", "State", "state/", Icons.Filled.Refresh, listOf(
        Example("CounterExample", "basics/state/CounterExample.kt") { CounterExample() },
        Example("ToggleExample", "basics/state/ToggleExample.kt") { ToggleExample() },
        Example("RememberSaveableExample", "basics/state/RememberSaveableExample.kt") { RememberSaveableExample() }
    )),
    Group("Basics", "Selection controls", "selection/", Icons.Filled.CheckCircle, listOf(
        Example("CheckboxExample", "basics/selection/CheckboxExample.kt") { CheckboxExample() },
        Example("SwitchExample", "basics/selection/SwitchExample.kt") { SwitchExample() },
        Example("RadioButtonExample", "basics/selection/RadioButtonExample.kt") { RadioButtonExample() },
        Example("SliderExample", "basics/selection/SliderExample.kt") { SliderExample() }
    )),
    Group("Basics", "Spacing and modifiers", "spacingmodifiers/", Icons.Filled.Straighten, listOf(
        Example("DividerExample", "basics/spacingmodifiers/DividerExample.kt") { DividerExample() },
        Example("SpacerExample", "basics/spacingmodifiers/SpacerExample.kt") { SpacerExample() },
        Example("ClickableBorderExample", "basics/spacingmodifiers/ClickableBorderExample.kt") { ClickableBorderExample() },
        Example("WeightExample", "basics/spacingmodifiers/WeightExample.kt") { WeightExample() }
    )),
    Group("Basics", "Progress indicators", "progress/", Icons.Filled.HourglassTop, listOf(
        Example("CircularProgressExample", "basics/progress/CircularProgressExample.kt") { CircularProgressExample() },
        Example("LinearProgressExample", "basics/progress/LinearProgressExample.kt") { LinearProgressExample() },
        Example("DownloadProgressExample", "basics/progress/DownloadProgressExample.kt") { DownloadProgressExample() }
    )),
    Group("Basics", "Chips and badges", "chips/", Icons.Filled.Sell, listOf(
        Example("ChipTypesExample", "basics/chips/ChipTypesExample.kt") { ChipTypesExample() },
        Example("FilterChipGroupExample", "basics/chips/FilterChipGroupExample.kt") { FilterChipGroupExample() },
        Example("BadgeExample", "basics/chips/BadgeExample.kt") { BadgeExample() }
    )),
    Group("Basics", "Dialogs", "dialogs/", Icons.Filled.QuestionAnswer, listOf(
        Example("AlertDialogExample", "basics/dialogs/AlertDialogExample.kt") { AlertDialogExample() },
        Example("CustomDialogExample", "basics/dialogs/CustomDialogExample.kt") { CustomDialogExample() },
        Example("SingleChoiceDialogExample", "basics/dialogs/SingleChoiceDialogExample.kt") { SingleChoiceDialogExample() },
        Example("DatePickerDialogExample", "basics/dialogs/DatePickerDialogExample.kt") { DatePickerDialogExample() }
    )),
    Group("Layouts", "Row", "layouts/row/", Icons.Filled.ViewColumn, listOf(
        Example("RowLayout", "layouts/row/RowLayout.kt") { com.soft.jetpackcompose.jetpack_compose.layouts.row.RowLayout() },
        Example("ColumnLayout", "layouts/row/ColumnLayout.kt") { com.soft.jetpackcompose.jetpack_compose.layouts.row.ColumnLayout() },
        Example("ColumnLayout2", "layouts/row/ColumnLayout2.kt") { com.soft.jetpackcompose.jetpack_compose.layouts.row.ColumnLayout2() },
        Example("VerticalColumnExample", "layouts/row/VerticalColumnExample.kt") { com.soft.jetpackcompose.jetpack_compose.layouts.row.VerticalColumnExample() },
        Example("RowArrangementExample", "layouts/row/RowArrangementExample.kt") { com.soft.jetpackcompose.jetpack_compose.layouts.row.RowArrangementExample() },
        Example("RowAlignmentExample", "layouts/row/RowAlignmentExample.kt") { com.soft.jetpackcompose.jetpack_compose.layouts.row.RowAlignmentExample() },
        Example("RowWeightExample", "layouts/row/RowWeightExample.kt") { com.soft.jetpackcompose.jetpack_compose.layouts.row.RowWeightExample() },
        Example("RowScrollExample", "layouts/row/RowScrollExample.kt") { com.soft.jetpackcompose.jetpack_compose.layouts.row.RowScrollExample() },
        Example("RowListItemExample", "layouts/row/RowListItemExample.kt") { com.soft.jetpackcompose.jetpack_compose.layouts.row.RowListItemExample() }
    )),
    Group("Layouts", "Column", "layouts/column/", Icons.Filled.TableRows, listOf(
        Example("ColumnLayout1", "layouts/column/ColumnLayout1.kt") { com.soft.jetpackcompose.jetpack_compose.layouts.column.ColumnLayout1() },
        Example("ColumnLayout21", "layouts/column/ColumnLayout21.kt") { com.soft.jetpackcompose.jetpack_compose.layouts.column.ColumnLayout21() },
        Example("VerticalColumnExample1", "layouts/column/VerticalColumnExample1.kt") { com.soft.jetpackcompose.jetpack_compose.layouts.column.VerticalColumnExample1() }
    )),
    Group("Layouts", "Box", "layouts/box/", Icons.Filled.Layers, listOf(
        Example("RowLayout2", "layouts/box/RowLayout2.kt") { com.soft.jetpackcompose.jetpack_compose.layouts.box.RowLayout2() },
        Example("ColumnLayout22", "layouts/box/ColumnLayout22.kt") { com.soft.jetpackcompose.jetpack_compose.layouts.box.ColumnLayout22() },
        Example("ColumnLayout222", "layouts/box/ColumnLayout222.kt") { com.soft.jetpackcompose.jetpack_compose.layouts.box.ColumnLayout222() },
        Example("BoxLayout2", "layouts/box/BoxLayout2.kt") { com.soft.jetpackcompose.jetpack_compose.layouts.box.BoxLayout2() },
        Example("VerticalColumnExample2", "layouts/box/VerticalColumnExample2.kt") { com.soft.jetpackcompose.jetpack_compose.layouts.box.VerticalColumnExample2() }
    )),
    Group("Layouts", "Modifiers", "modifiers/", Icons.Filled.Tune, listOf(
        Example("ModifierExample", "layouts/modifiers/ModifierExample.kt") { com.soft.jetpackcompose.jetpack_compose.layouts.modifiers.ModifierExample() }
    )),
    Group("Components", "Card", "card/", Icons.Filled.CreditCard, listOf(
        Example("CardExample", "components/card/CardExample.kt") { CardExample() },
        Example("CardExample2", "components/card/CardExample2.kt") { CardExample2() }
    )),
    Group("Lists", "Lazy lists", "lists/lazylists/", Icons.Filled.GridView, listOf(
        Example("LazyColumnExample", "lists/lazylists/LazyColumnExample.kt") { LazyColumnExample() },
        Example("LazyRowExample", "lists/lazylists/LazyRowExample.kt") { LazyRowExample() },
        Example("LazyGridExample", "lists/lazylists/LazyGridExample.kt") { LazyGridExample() },
        Example("StickyHeaderExample", "lists/lazylists/StickyHeaderExample.kt") { StickyHeaderExample() }
    )),
    Group("Animation", "Basic animations", "animation/basicanimations/", Icons.Filled.PlayCircle, listOf(
        Example("AnimatedVisibilityExample", "animation/basicanimations/AnimatedVisibilityExample.kt") { AnimatedVisibilityExample() },
        Example("AnimateAsStateExample", "animation/basicanimations/AnimateAsStateExample.kt") { AnimateAsStateExample() },
        Example("ExpandableCardExample", "animation/basicanimations/ExpandableCardExample.kt") { ExpandableCardExample() },
        Example("CrossfadeExample", "animation/basicanimations/CrossfadeExample.kt") { CrossfadeExample() },
        Example("InfiniteTransitionExample", "animation/basicanimations/InfiniteTransitionExample.kt") { InfiniteTransitionExample() }
    )),
    Group("Navigation", "Navigation basics", "navigation/navigationbasics/", Icons.Filled.Explore, listOf(
        Example("BasicNavigationExample", "navigation/navigationbasics/BasicNavigationExample.kt") { BasicNavigationExample() },
        Example("NavArgumentsExample", "navigation/navigationbasics/NavArgumentsExample.kt") { NavArgumentsExample() },
        Example("BottomNavigationExample", "navigation/navigationbasics/BottomNavigationExample.kt") { BottomNavigationExample() },
        Example("NavigationDrawerExample", "navigation/navigationbasics/NavigationDrawerExample.kt") { NavigationDrawerExample() }
    )),
    Group("State management", "ViewModel basics", "statemanagement/viewmodelbasics/", Icons.Filled.Storage, listOf(
        Example("StateHoistingExample", "statemanagement/viewmodelbasics/StateHoistingExample.kt") { StateHoistingExample() },
        Example("CounterViewModelExample", "statemanagement/viewmodelbasics/CounterViewModelExample.kt") { CounterViewModelExample() },
        Example("UiStateExample", "statemanagement/viewmodelbasics/UiStateExample.kt") { UiStateExample() },
        Example("TodoViewModelExample", "statemanagement/viewmodelbasics/TodoViewModelExample.kt") { TodoViewModelExample() }
    )),
    Group("Side effects", "Side effects", "sideeffects/effectsbasics/", Icons.Filled.Bolt, listOf(
        Example("LaunchedEffectExample", "sideeffects/effectsbasics/LaunchedEffectExample.kt") { LaunchedEffectExample() },
        Example("DisposableEffectExample", "sideeffects/effectsbasics/DisposableEffectExample.kt") { DisposableEffectExample() },
        Example("CoroutineScopeExample", "sideeffects/effectsbasics/CoroutineScopeExample.kt") { CoroutineScopeExample() },
        Example("DerivedStateExample", "sideeffects/effectsbasics/DerivedStateExample.kt") { DerivedStateExample() }
    )),
    Group("Theming", "Theme basics", "theming/themebasics/", Icons.Filled.Palette, listOf(
        Example("ColorRolesExample", "theming/themebasics/ColorRolesExample.kt") { ColorRolesExample() },
        Example("ThemeSwitcherExample", "theming/themebasics/ThemeSwitcherExample.kt") { ThemeSwitcherExample() },
        Example("TypographyThemeExample", "theming/themebasics/TypographyThemeExample.kt") { TypographyThemeExample() },
        Example("ShapesThemeExample", "theming/themebasics/ShapesThemeExample.kt") { ShapesThemeExample() }
    )),
    Group("Gestures", "Gesture basics", "gestures/gesturebasics/", Icons.Filled.PanTool, listOf(
        Example("ClickGesturesExample", "gestures/gesturebasics/ClickGesturesExample.kt") { ClickGesturesExample() },
        Example("DragExample", "gestures/gesturebasics/DragExample.kt") { DragExample() },
        Example("SwipeToDismissExample", "gestures/gesturebasics/SwipeToDismissExample.kt") { SwipeToDismissExample() },
        Example("ZoomRotateExample", "gestures/gesturebasics/ZoomRotateExample.kt") { ZoomRotateExample() }
    )),
    Group("Canvas", "Canvas drawing", "canvas/canvasdrawing/", Icons.Filled.Brush, listOf(
        Example("CanvasShapesExample", "canvas/canvasdrawing/CanvasShapesExample.kt") { CanvasShapesExample() },
        Example("CanvasPathExample", "canvas/canvasdrawing/CanvasPathExample.kt") { CanvasPathExample() },
        Example("CanvasClockExample", "canvas/canvasdrawing/CanvasClockExample.kt") { CanvasClockExample() },
        Example("DrawingPadExample", "canvas/canvasdrawing/DrawingPadExample.kt") { DrawingPadExample() }
    )),
    Group("Canvas", "Canvas animation", "canvas/canvasanimation/", Icons.Filled.AutoAwesome, listOf(
        Example("SpinningLoaderExample", "canvas/canvasanimation/SpinningLoaderExample.kt") { SpinningLoaderExample() },
        Example("BouncingBallExample", "canvas/canvasanimation/BouncingBallExample.kt") { BouncingBallExample() },
        Example("ProgressRingExample", "canvas/canvasanimation/ProgressRingExample.kt") { ProgressRingExample() },
        Example("ParticlesExample", "canvas/canvasanimation/ParticlesExample.kt") { ParticlesExample() }
    )),
    Group("Pager", "Pager basics", "pager/pagerbasics/", Icons.Filled.ViewCarousel, listOf(
        Example("PagerBasicsExample", "pager/pagerbasics/PagerBasicsExample.kt") { PagerBasicsExample() },
        Example("PagerTabsExample", "pager/pagerbasics/PagerTabsExample.kt") { PagerTabsExample() },
        Example("OnboardingPagerExample", "pager/pagerbasics/OnboardingPagerExample.kt") { OnboardingPagerExample() },
        Example("CarouselPagerExample", "pager/pagerbasics/CarouselPagerExample.kt") { CarouselPagerExample() }
    )),
    Group("Testing", "Testing basics", "testing/testingbasics/", Icons.Filled.BugReport, listOf(
        Example("LoginFormExample", "testing/testingbasics/LoginFormExample.kt") { LoginFormExample() },
        Example("CounterTestExample", "testing/testingbasics/CounterTestExample.kt") { CounterTestExample() },
        Example("ListTestExample", "testing/testingbasics/ListTestExample.kt") { ListTestExample() },
        Example("TestCodeExample", "testing/testingbasics/TestCodeExample.kt") { TestCodeExample() }
    )),
    Group("Adaptive", "Adaptive layouts", "adaptive/adaptivebasics/", Icons.Filled.DevicesFold, listOf(
        Example("WindowSizeExample", "adaptive/adaptivebasics/WindowSizeExample.kt") { WindowSizeExample() },
        Example("BoxWithConstraintsExample", "adaptive/adaptivebasics/BoxWithConstraintsExample.kt") { BoxWithConstraintsExample() },
        Example("AdaptiveGridExample", "adaptive/adaptivebasics/AdaptiveGridExample.kt") { AdaptiveGridExample() },
        Example("ListDetailExample", "adaptive/adaptivebasics/ListDetailExample.kt") { ListDetailExample() }
    )),
    Group("Custom layouts", "Custom layout basics", "customlayouts/customlayoutbasics/", Icons.Filled.DashboardCustomize, listOf(
        Example("CustomLayoutExample", "customlayouts/customlayoutbasics/CustomLayoutExample.kt") { CustomLayoutExample() },
        Example("FlowRowExample", "customlayouts/customlayoutbasics/FlowRowExample.kt") { FlowRowExample() },
        Example("CustomModifierExample", "customlayouts/customlayoutbasics/CustomModifierExample.kt") { CustomModifierExample() },
        Example("IntrinsicSizeExample", "customlayouts/customlayoutbasics/IntrinsicSizeExample.kt") { IntrinsicSizeExample() }
    )),
    Group("Refresh and search", "Refresh and search", "refreshsearch/refreshsearchbasics/", Icons.Filled.Search, listOf(
        Example("PullToRefreshExample", "refreshsearch/refreshsearchbasics/PullToRefreshExample.kt") { PullToRefreshExample() },
        Example("SearchFilterExample", "refreshsearch/refreshsearchbasics/SearchFilterExample.kt") { SearchFilterExample() },
        Example("LoadMoreExample", "refreshsearch/refreshsearchbasics/LoadMoreExample.kt") { LoadMoreExample() },
        Example("ScreenStatesExample", "refreshsearch/refreshsearchbasics/ScreenStatesExample.kt") { ScreenStatesExample() }
    )),
    Group("Performance", "Performance basics", "performance/performancebasics/", Icons.Filled.Speed, listOf(
        Example("RecompositionCountExample", "performance/performancebasics/RecompositionCountExample.kt") { RecompositionCountExample() },
        Example("KeyedListExample", "performance/performancebasics/KeyedListExample.kt") { KeyedListExample() },
        Example("RememberExpensiveExample", "performance/performancebasics/RememberExpensiveExample.kt") { RememberExpensiveExample() },
        Example("DeferredReadExample", "performance/performancebasics/DeferredReadExample.kt") { DeferredReadExample() }
    )),
    Group("Forms", "Forms and validation", "forms/formbasics/", Icons.Filled.EditNote, listOf(
        Example("FormLoginExample", "forms/formbasics/FormLoginExample.kt") { FormLoginExample() },
        Example("FormRegistrationExample", "forms/formbasics/FormRegistrationExample.kt") { FormRegistrationExample() },
        Example("PasswordStrengthExample", "forms/formbasics/PasswordStrengthExample.kt") { PasswordStrengthExample() },
        Example("TouchedFieldsExample", "forms/formbasics/TouchedFieldsExample.kt") { TouchedFieldsExample() }
    )),
    Group("Sheets and menus", "Sheets and menus", "sheetsmenus/sheetsmenusbasics/", Icons.Filled.MoreVert, listOf(
        Example("BottomSheetExample", "sheetsmenus/sheetsmenusbasics/BottomSheetExample.kt") { BottomSheetExample() },
        Example("DropdownMenuExample", "sheetsmenus/sheetsmenusbasics/DropdownMenuExample.kt") { DropdownMenuExample() },
        Example("SelectFieldExample", "sheetsmenus/sheetsmenusbasics/SelectFieldExample.kt") { SelectFieldExample() },
        Example("LongPressMenuExample", "sheetsmenus/sheetsmenusbasics/LongPressMenuExample.kt") { LongPressMenuExample() }
    )),
    Group("Screens", "Scaffold", "scaffold/", Icons.Filled.Dashboard, listOf(
        Example("ScaffoldDemo", "screens/scaffold/ScaffoldDemo.kt") { P13_Scaffold_Demo() },
        Example("ScaffoldDemo2", "screens/scaffold/ScaffoldDemo2.kt") { P14_Scaffold_Demo2() }
    )),
    Group("Feedback", "Toast and SnackBar", "toastsnackbar/", Icons.Filled.ChatBubble, listOf(
        Example("ToastDemo", "feedback/toastsnackbar/ToastDemo.kt") { Icon_Click_Toast_Demo() },
        Example("SnackBarDemo", "feedback/toastsnackbar/SnackBarDemo.kt") { SnackBar_Demo() }
    ))
)

private fun groupRoute(group: Int) = "group_$group"
private fun route(group: Int, example: Int) = "demo_${group}_$example"

@Composable
fun DemoApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = MENU_ROUTE) {
        // Page 1: the groups
        composable(MENU_ROUTE) {
            DemoMenuScreen(onGroupClick = { g -> navController.navigate(groupRoute(g)) { launchSingleTop = true } })
        }

        groups.forEachIndexed { g, group ->
            // Page 2: the numbered list of examples in a group
            composable(groupRoute(g)) {
                GroupScreen(
                    group = group,
                    onBack = { navController.popBackStack() },
                    onExampleClick = { e -> navController.navigate(route(g, e)) { launchSingleTop = true } }
                )
            }

            // Page 3: one example (Preview and Code tabs)
            group.examples.forEachIndexed { e, example ->
                composable(route(g, e)) {
                    DemoScreen(
                        title = "${group.title}  -  ${example.name}",
                        sourcePath = SOURCE_DIR + example.file,
                        onBack = { navController.popBackStack() },
                        content = example.content
                    )
                }
            }
        }
    }
}

/** Small icon (res/drawable) shown beside each section heading. */
private fun sectionIcon(section: String): Int = when (section) {
    "Basics" -> R.drawable.ic_star
    "Layouts" -> R.drawable.ic_leaf
    "Components" -> R.drawable.ic_heart
    "Lists" -> R.drawable.ic_moon
    "Animation" -> R.drawable.ic_star
    "Navigation" -> R.drawable.ic_leaf
    "State management" -> R.drawable.ic_heart
    "Side effects" -> R.drawable.ic_moon
    "Theming" -> R.drawable.ic_heart
    "Gestures" -> R.drawable.ic_leaf
    "Canvas" -> R.drawable.ic_cloud
    "Pager" -> R.drawable.ic_star
    "Testing" -> R.drawable.ic_moon
    "Adaptive" -> R.drawable.ic_leaf
    "Custom layouts" -> R.drawable.ic_moon
    "Refresh and search" -> R.drawable.ic_sun
    "Performance" -> R.drawable.ic_star
    "Forms" -> R.drawable.ic_heart
    "Sheets and menus" -> R.drawable.ic_moon
    "Screens" -> R.drawable.ic_cloud
    else -> R.drawable.ic_sun
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DemoMenuScreen(onGroupClick: (group: Int) -> Unit) {
    // number of each topic in the order it is shown on this page (sections group their topics together)
    val numbers = remember {
        groups.withIndex().groupBy { it.value.section }.values.flatten()
            .mapIndexed { shown, indexed -> indexed.index to shown + 1 }.toMap()
    }
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            LargeTopAppBar(
                title = { Text("Compose practice", fontWeight = FontWeight.Bold) },
                scrollBehavior = scrollBehavior,
                modifier = Modifier.headerShadow(),
                colors = headerColors()
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            groups.withIndex().groupBy { it.value.section }.forEach { (section, indexed) ->
                item(key = "section_$section") {
                    Row(
                        modifier = Modifier.padding(start = 4.dp, top = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            painter = painterResource(sectionIcon(section)),
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = section,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                }
                items(indexed, key = { it.value.title }) { (g, group) ->
                    GroupCard(number = numbers[g] ?: (g + 1), group = group, onClick = { onGroupClick(g) })
                }
            }
        }
    }
}

/** A group on the first page: icon, title, number of examples and an arrow. */
@Composable
private fun GroupCard(number: Int, group: Group, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.primaryContainer) {
                Icon(group.icon, contentDescription = null, modifier = Modifier.padding(12.dp))
            }
            Column(modifier = Modifier.weight(1f)) {
                Text("$number. ${group.title}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(
                    "${group.examples.size} examples",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

/** The second page: the numbered list of examples in one group. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun GroupScreen(group: Group, onBack: () -> Unit, onExampleClick: (example: Int) -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier.headerShadow(),
                colors = headerColors(),
                title = { Text(group.title) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            itemsIndexed(group.examples) { index, example ->
                Card(
                    onClick = { onExampleClick(index) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("${index + 1}. ${example.name}", style = MaterialTheme.typography.titleMedium)
                            Text(
                                example.file.substringAfterLast('/'),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DemoScreen(
    title: String,
    sourcePath: String,
    onBack: () -> Unit,
    content: @Composable () -> Unit
) {
    var tab by rememberSaveable { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier.headerShadow(),
                colors = headerColors(),
                title = { Text(title) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
        ) {
            PrimaryTabRow(selectedTabIndex = tab) {
                Tab(selected = tab == 0, onClick = { tab = 0 }, text = { Text("Preview") })
                Tab(selected = tab == 1, onClick = { tab = 1 }, text = { Text("Code") })
            }
            Box(modifier = Modifier.fillMaxSize()) {
                if (tab == 0) content() else CodeView(sourcePath)
            }
        }
    }
}

/** Shows the .kt file (bundled in the app's assets) as scrollable monospace text. */
@Composable
private fun CodeView(path: String) {
    val context = LocalContext.current
    val code = remember(path) {
        runCatching { context.assets.open(path).bufferedReader().use { it.readText() } }
            .getOrElse { "Could not load $path" }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .verticalScroll(rememberScrollState())
            .horizontalScroll(rememberScrollState())
            .padding(12.dp)
    ) {
        Text(
            text = code,
            fontFamily = FontFamily.Monospace,
            fontSize = 12.sp,
            lineHeight = 17.sp,
            softWrap = false
        )
    }
}

/** Header background and text colours. Change them here. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun headerColors() = TopAppBarDefaults.topAppBarColors(
    containerColor = MaterialTheme.colorScheme.primaryContainer,
    scrolledContainerColor = MaterialTheme.colorScheme.primaryContainer,
    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
    navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
)

/** Coloured shadow under the header. Change the colour or elevation here. */
@Composable
private fun Modifier.headerShadow(): Modifier {
    val shadowColor = MaterialTheme.colorScheme.primary
    return shadow(
        elevation = 12.dp,
        ambientColor = shadowColor,
        spotColor = shadowColor
    )
}
