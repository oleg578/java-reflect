import java.lang.reflect.Field;

public class Hack {

    public static void changePrivateFieldValueOf(Object clazz, String fieldName, Object newValue) throws
            NoSuchFieldException, IllegalAccessException {
        Field fld = clazz.getClass().getDeclaredField(fieldName);
        fld.setAccessible(true);
        fld.set(clazz, newValue);
    }
}
