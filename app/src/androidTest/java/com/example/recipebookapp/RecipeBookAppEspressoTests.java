package com.example.recipebookapp;

import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withContentDescription;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import androidx.test.espresso.Espresso;
import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.contrib.RecyclerViewActions;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class RecipeBookAppEspressoTests {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule = new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void testIsCategoryRecyclerViewVisible() {
        Espresso.onView(withId(R.id.rv_main_category))
                .check(matches(isDisplayed()));
    }


    @Test
    public void testIsDishesRecyclerViewVisible() {
        Espresso.onView(withId(R.id.rv_sub_category))
                .check(matches(isDisplayed()));
    }


    @Test
    public void testSearchActivityLaunch() {
        Espresso.onView(withContentDescription("More options")).perform(click());
        Espresso.onView(withText("Search Engine")).perform(click());
        Espresso.onView(withId(R.id.search_button))
                .check(matches(isDisplayed()));
    }


    @Test
    public void testLogoutFunctionality() {
        Espresso.onView(withContentDescription("More options")).perform(click());
        Espresso.onView(withText("Log out")).perform(click());
        Espresso.onView(ViewMatchers.withId(R.id.loginBtn))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }


    @Test
    public void testFavoriteActivityLaunchAndRecyclerView() {
        Espresso.onView(withContentDescription("More options")).perform(click());
        Espresso.onView(withText("Favorites")).perform(click());
        Espresso.onView(withId(R.id.recyclerViewFavorite))
                .check(matches(isDisplayed()));
    }


    @Test
    public void testIsToolbarVisible() {
        Espresso.onView(withId(R.id.toolbar))
                .check(matches(isDisplayed()));
    }


    @Test
    public void testCategoryRecyclerViewScroll() {
        Espresso.onView(withId(R.id.rv_main_category))
                .perform(ViewActions.scrollTo());
    }

    @Test
    public void testDishesRecyclerViewScroll() {
        Espresso.onView(withId(R.id.rv_sub_category))
                .perform(ViewActions.scrollTo());
    }

    @Test
    public void testClickOnDishItem() {
        Espresso.onView(withId(R.id.rv_sub_category))
                .perform(RecyclerViewActions.actionOnItemAtPosition(0, click()));
    }

}
