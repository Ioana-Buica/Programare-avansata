import java.beans.BeanInfo;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Random;

import static org.mockito.Mockito.mock;

public class LoadClass {

    public static void detailsClass(String nameFile)
    {
        try {
            Class<?> clazz = Class.forName(nameFile);

            Method[] methods = clazz.getMethods();

            System.out.println("\n--- public methods : -------------------------------------------\n");
            for (Method method:methods){
                System.out.println(method);

            }
            System.out.println("\n");

            methods = clazz.getDeclaredMethods();

            System.out.println("\n--- declared methods : -------------------------------------------");
            for (Method method:methods){
                System.out.println("\n" + method);
                System.out.println("Annotations: " + Arrays.toString(method.getAnnotations()));
                System.out.println("Parameters: " + Arrays.toString(method.getParameters()));

                // Identify all public classes annotated with @Test
                // and invoke the methods annotated with @Test, whether static or not.
                // If a method requires primitive (at least int) or String arguments,
                // generate mock values for them.

                Annotation[] annotations = method.getAnnotations();

                for (Annotation annotation:annotations){
                    if(annotation.toString().equals("@Test()")){
                        if(method.getParameters().length < 1) {
                            if(!method.toString().contains("static")){
                                try {
                                    method.setAccessible(true);
                                    method.invoke(null);
                                } catch (IllegalAccessException | InvocationTargetException e) {
                                    e.printStackTrace();
                                }
                            }
                            else {
                                try {
                                    method.invoke(null);
                                } catch (IllegalAccessException | InvocationTargetException e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                        else {
                            for (Parameter parameter:method.getParameters()) {
                                if (parameter.getType().toString().equals("int")) {

                                    // generate a random number
                                    Random rand = new Random();
                                    int upperbound = 25;

                                    //generate random values from 0-24
                                    int int_random = rand.nextInt(upperbound);

                                    try {
                                        method.invoke(null, int_random);
                                    } catch (IllegalAccessException | InvocationTargetException e) {
                                        e.printStackTrace();
                                    }
                                }

                                if (parameter.getType().toString().contains("String")) {

                                    // generate a random String
                                    int leftLimit = 97; // letter 'a'
                                    int rightLimit = 122; // letter 'z'
                                    int targetStringLength = 10;
                                    Random random = new Random();

                                    String generatedString = random.ints(leftLimit, rightLimit + 1)
                                            .limit(targetStringLength)
                                            .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                                            .toString();

                                    try {
                                        method.invoke(null, generatedString);

                                    } catch (IllegalAccessException | InvocationTargetException e) {
                                        e.printStackTrace();
                                    }
                                }
                            }
                        }
                    }
                }
            }
            System.out.println("\n");

            BeanInfo info;
            try {
                info = Introspector.getBeanInfo(clazz);

                System.out.println("\n--- bean info ---------------------------------------\n");
                System.out.println(info.getClass() );
                System.out.println(Arrays.toString(info.getAdditionalBeanInfo()) );
                System.out.println(Arrays.toString(info.getEventSetDescriptors()) );
                System.out.println(Arrays.toString(info.getMethodDescriptors()) );
                System.out.println(info.getBeanDescriptor() );
                System.out.println(info.getDefaultPropertyIndex() );
                System.out.println(info.getDefaultEventIndex() );
                System.out.println(Arrays.toString(info.getPropertyDescriptors()));

                System.out.println("\n--- PropertyDescriptor: ------------------------------------------\n");
                for (PropertyDescriptor pd : info.getPropertyDescriptors()) {
                    System.out.println(pd.getName() );
                    System.out.println(pd.getReadMethod());
                    System.out.println(pd.getWriteMethod());
                    System.out.println(pd.getPropertyType());
                    System.out.println(pd.getShortDescription());
                    System.out.println(pd.getPropertyEditorClass());
                    System.out.println(pd.getDisplayName());
                    System.out.println("\n");
                }

            } catch (IntrospectionException e) {
                e.printStackTrace();
            }

            // Print a statistics regarding the tests
            try {
                MyTestFramework.test(nameFile);
            } catch (Exception e) {
                e.printStackTrace();
            }

        } catch (ClassNotFoundException e) {
            System.out.println("No class file match found for " + nameFile);
        }
    }
}
