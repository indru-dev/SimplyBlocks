package nullworks.simply.blocks.contracts;

import javax.annotation.processing.AbstractProcessor;
import javax.annotation.processing.RoundEnvironment;
import javax.annotation.processing.SupportedAnnotationTypes;
import javax.annotation.processing.SupportedSourceVersion;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.TypeElement;
import javax.tools.Diagnostic;
import java.util.Set;


@SupportedAnnotationTypes("nullworks.simply.blocks.contracts.SimplyRegistry")
@SupportedSourceVersion(SourceVersion.RELEASE_25)
public class SimplyRegistryProcessor extends AbstractProcessor {

    @Override
    public boolean process(
            Set<? extends TypeElement> annotations,
            RoundEnvironment env
    ) {
        for (Element element : env.getElementsAnnotatedWith(SimplyRegistry.class)) {

            if (!(element instanceof TypeElement type)) continue;
            String method = type.getAnnotation(SimplyRegistry.class).method();

            boolean found = processingEnv.getElementUtils()
                    .getAllMembers(type)
                    .stream()
                    .anyMatch(
                            e -> e.getKind() == ElementKind.METHOD
                            && e.getModifiers().contains(Modifier.PUBLIC)
                            && e.getSimpleName().contentEquals(method)
                    );

            if (!found) {
                processingEnv.getMessager().printMessage(
                        Diagnostic.Kind.ERROR,
                        "Class '" + type.getSimpleName()
                                + "' has no method named 'SimplyRegister'. This method is required.",
                        type
                );
            }

        }
        return false;
    }
}
