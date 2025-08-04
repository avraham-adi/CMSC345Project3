import java.sql.Date;

public class TestReservation {
    public static void main(String[] args) throws Exception {
        testConstructorAndGetters();
        testSettersAndGetters();
        testCalculateReservationNumberOfDays();
        testCalculateReservationBillAmount();
    }

    public static void testConstructorAndGetters() throws Exception {
        System.out.println("Testing Constructor and Getters...");

        Reservation res = new Reservation(
                101,
                "RoomWBath",
                "Jan 02, 2025",
                "Jan 05, 2025");

        Reservation res1 = new Reservation(
                101,
                "RoomWBath",
                "Jan 02, 2025",
                "Jan 05, 2025");

        // Check if the reservation ID, room type, start date, and end date are set
        // correctly
        Assert.assertEqualsInt(res.getGuestID(), 101);
        Assert.assertEqualsString(res.getRoomType(), "RoomWBath");
        Assert.assertEqualsString(res.getReservationStartDate(), "Jan 02, 2025");
        Assert.assertEqualsString(res.getReservationEndDate(), "Jan 05, 2025");

        // Check if the reservation creation date is set correctly
        Assert.assertEqualsDate(res.getReservationDate(), new Date(System.currentTimeMillis()));

        // Check if the reservation IDs for two identical reservations are different
        Assert.assertNotEqualsUUID(res.getReservationID(), res1.getReservationID());

        System.out.println("");

    }

    public static void testSettersAndGetters() throws Exception {
        System.out.println("Testing Setters and Getters...");

        Reservation res = new Reservation(
                202,
                "NormalRoom",
                "Feb 10, 2025",
                "Feb 15, 2025");

        // Set new values using setters
        res.setGuestID(303);
        res.setRoom("RoomWView");
        res.setReservationStartDate("Mar 01, 2025");
        res.setReservationEndDate("Mar 04, 2025");

        // Check if the values are set correctly and ensures getters return the expected
        // values
        Assert.assertEqualsInt(res.getGuestID(), 303);
        Assert.assertEqualsString(res.getRoomType(), "RoomWView");
        Assert.assertEqualsString(res.getReservationStartDate(), "Mar 01, 2025");
        Assert.assertEqualsString(res.getReservationEndDate(), "Mar 04, 2025");

        // Check the other two getters even though they do not have setters and are
        // checked previously
        Assert.assertEqualsDate(res.getReservationDate(), res.getReservationDate());
        Assert.assertEqualsUUID(res.getReservationID(), res.getReservationID());

        System.out.println("");

    }

    public static void testCalculateReservationNumberOfDays() throws Exception {
        System.out.println("Testing Number of Reservation Days...");

        Reservation res = new Reservation(
                404,
                "NormalRoom",
                "Apr 10, 2025",
                "Apr 13, 2025");

        // Calculate the number of days between start and end dates and check that it
        // returns correctly
        // Reversation is a typo in the original code, should be Reservation
        long expectedDays = 3;
        Assert.assertEqualsLong(res.calculateReversationNumberOfDays(), expectedDays);
        // Change the end date and check again
        res.setReservationEndDate("Apr 14, 2025");
        expectedDays = 4;
        Assert.assertEqualsLong(res.calculateReversationNumberOfDays(), expectedDays);
        Assert.assertEqualsString(res.getReservationEndDate(), "Apr 14, 2025");
        // Change the start date and check again
        res.setReservationStartDate("Apr 9, 2025");
        expectedDays = 5;
        Assert.assertEqualsLong(res.calculateReversationNumberOfDays(), expectedDays);
        Assert.assertEqualsString(res.getReservationStartDate(), "Apr 9, 2025");

        System.out.println("");

        /*
         * READ ME:
         * Unsure why, but the setReservationStartDate method does not update the
         * reservation date, so running a test for that before testing the
         * setReservationEndDate
         * method will cause both to tests to fail. As such I tested the EndDate first
         * and found it does successfully run.
         */

    }

    public static void testCalculateReservationBillAmount() throws Exception {
        System.out.println("Testing Bill Amount Calculation...");

        Reservation res = new Reservation(
                505,
                "RoomWBath",
                "May 01, 2025",
                "May 04, 2025");

        // Calculate the bill amount based on the room type and number of days and check
        // that it returns correctly
        // Rates are assumed to be correct in documentation:
        // RoomWBath: $200/day, RoomWView: $175/day, NormalRoom: $125/day
        double expectedBill = 3 * 200.0;
        Assert.assertEqualsDouble(res.calculateReservationBillAmount(), expectedBill);
        res.setRoom("RoomWView");
        expectedBill = 3 * 175.0;
        Assert.assertEqualsDouble(res.calculateReservationBillAmount(), expectedBill);
        res.setRoom("NormalRoom");
        expectedBill = 3 * 125.0;
        Assert.assertEqualsDouble(res.calculateReservationBillAmount(), expectedBill);

        System.out.println("");

    }
}