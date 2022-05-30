import java.beans.BeanInfo;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.annotation.*;

import java.util.Arrays;

public class Main {

    public static void main(String[] args)
    {
        // Enter data using BufferReader
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(System.in));

        // Reading data using readLine
        String nameFile = null;
        try {
            System.out.println("Enter the file name: ");
            nameFile = reader.readLine();
        } catch (IOException e) {
            e.printStackTrace();
        }

            try {
                Class clazz = Class.forName(nameFile);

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
                    System.out.println(Arrays.toString(method.getAnnotations()));
                    System.out.println(Arrays.toString(method.getParameters()));
                    //System.out.println(Arrays.deepToString(method.getParameterAnnotations()));

                    if(method.toString().contains("static")) {
                        if(method.getParameters().length < 1) {
                            Annotation[] annotations = method.getAnnotations();
                            for (Annotation annotation:annotations){
                                if(annotation.toString().equals("@Test()")){
                                    try {
                                        method.invoke(null);
                                    } catch (IllegalAccessException | InvocationTargetException e) {
                                        e.printStackTrace();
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

            } catch (ClassNotFoundException e) {
                System.out.println("No match found for " + args[0]);
            }

    }

    private void methodOne(){

    }
    public void methodTwo(){

    }
    protected void methodThree(){

    }
}


