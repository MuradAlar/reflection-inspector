package org;

import java.lang.reflect.*;

public class Inspector {

    public static void inspect(Object obj) {

        if (obj == null) {
            System.out.println("Object is null");
            return;
        }

        Class<? extends Object> c = obj.getClass();
        System.out.println("Inspecting Class: " + c.getName());


        System.out.println("Fields list:");
        Field[] allFields = c.getDeclaredFields();

        for (Field f : allFields) {
            try {
                f.setAccessible(true);

                String access = "";
                int mod = f.getModifiers();
                if (Modifier.isPrivate(mod)) access = "private";
                if (Modifier.isPublic(mod)) access = "public";

                String typeName = f.getType().getName();
                Object val = f.get(obj);

                System.out.println("  -> [" + access + "] [" + typeName + "] " + f.getName() + " = " + val);
            } catch (Exception e) {
                System.out.println("Error getting field: " + e.getMessage());
            }
        }

        //methods
        System.out.println("Methods list:");
        Method[] allMethods = c.getDeclaredMethods();
        for (Method m : allMethods) {
            System.out.println("  -> Method: " + m.getName());

            if (m.getName().equals("reset") || m.getName().equals("init")) {
                try {
                    System.out.println("Found a start method, calling it now...");
                    m.invoke(obj);
                } catch (Exception e) {
                    System.out.println("Could not invoke method");
                }
            }
        }
    }
}