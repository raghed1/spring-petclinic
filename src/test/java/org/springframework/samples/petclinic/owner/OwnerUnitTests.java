package org.springframework.samples.petclinic.owner;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class OwnerUnitTests {

	@Test
	void shouldStoreFirstAndLastName() {
		Owner owner = new Owner();
		owner.setFirstName("Raghd");
		owner.setLastName("Selmi");

		assertEquals("Raghd", owner.getFirstName());
		assertEquals("Selmi", owner.getLastName());
	}

}
