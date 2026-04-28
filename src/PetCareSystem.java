import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PetCareSystem {
    public static void main(String[] args) {

        PetOwner owner = new PetOwner("Silvia");
        Veterinarian vet = new Veterinarian("Dr. Smith");

        Pet pet = new Pet("Luna", "Dog", owner);
        owner.addPet(pet);

        Appointment appointment = new Appointment(pet, vet, LocalDateTime.now());

        Treatment treatment = new Treatment("Routine check-up", "Vitamins");
        pet.medicalRecord.addTreatment(treatment);

        System.out.println("PET CARE SYSTEM DEMO");
        System.out.println("--------------------");
        System.out.println("Owner: " + owner.name);
        System.out.println("Pet: " + pet.name + " (" + pet.species + ")");
        System.out.println("Veterinarian: " + vet.name);
        System.out.println("Appointment: " + appointment.getInfo());
        System.out.println("Treatment: " + treatment.description + " - " + treatment.medication);
    }
}

class PetOwner {
    String name;
    List<Pet> pets = new ArrayList<>();

    PetOwner(String name) {
        this.name = name;
    }

    void addPet(Pet pet) {
        pets.add(pet);
    }
}

class Veterinarian {
    String name;

    Veterinarian(String name) {
        this.name = name;
    }
}

class Pet {
    String name;
    String species;
    PetOwner owner;
    MedicalRecord medicalRecord;

    Pet(String name, String species, PetOwner owner) {
        this.name = name;
        this.species = species;
        this.owner = owner;
        this.medicalRecord = new MedicalRecord(this);
    }
}

class MedicalRecord {
    Pet pet;
    List<Treatment> treatments = new ArrayList<>();

    MedicalRecord(Pet pet) {
        this.pet = pet;
    }

    void addTreatment(Treatment treatment) {
        treatments.add(treatment);
    }
}

class Treatment {
    String description;
    String medication;

    Treatment(String description, String medication) {
        this.description = description;
        this.medication = medication;
    }
}

class Appointment {
    Pet pet;
    Veterinarian veterinarian;
    LocalDateTime dateTime;

    Appointment(Pet pet, Veterinarian veterinarian, LocalDateTime dateTime) {
        this.pet = pet;
        this.veterinarian = veterinarian;
        this.dateTime = dateTime;
    }

    String getInfo() {
        return pet.name + " has an appointment with " + veterinarian.name + " at " + dateTime;
    }
}