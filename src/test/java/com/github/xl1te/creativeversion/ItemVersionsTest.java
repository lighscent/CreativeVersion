package com.github.xl1te.creativeversion;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ItemVersionsTest {
	@Test
	void comparesVersionsNumerically() {
		assertTrue(ItemVersions.compare("1.9", "1.21") < 0);
		assertTrue(ItemVersions.compare("1.20.5", "1.20.4") > 0);
		assertTrue(ItemVersions.compare("1.21", "1.21.0") == 0);
		assertTrue(ItemVersions.compare("26.1", "26.3") < 0);
		assertTrue(ItemVersions.compare("26.3", "26.4") < 0);
		assertTrue(ItemVersions.compare("26.4", "26.4.1") < 0);
	}

	@Test
	void marksItemsAddedIn264() {
		ItemVersions.load();
		assertTrue(ItemVersions.addedAfter("brittle_ice", "26.3"));
		assertFalse(ItemVersions.addedAfter("brittle_ice", "26.4"));
		assertFalse(ItemVersions.addedAfter("brittle_ice", "26.4.1"));
	}
}
