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

@SupportedAnnotationTypes("nullworks.simply.blocks.contracts.SimplyDerived")
@SupportedSourceVersion(SourceVersion.RELEASE_25)
public class SimplySourceProcessor extends AbstractProcessor {

    // Process @SimplyDerived
    @Override
    public boolean process(
            Set<? extends TypeElement> annotations,
            RoundEnvironment env
    ) {
        for (Element element : env.getElementsAnnotatedWith(SimplyDerived.class)) {

            if (!(element instanceof TypeElement type)) continue;

            String method = element.getAnnotation(SimplyDerived.class).method();
            boolean found = false;

            for (Element member : type.getEnclosedElements()) {

                if (member.getKind() != ElementKind.METHOD) continue;
                if (!member.getSimpleName().contentEquals(method)) continue;
                if (member.getModifiers().contains(Modifier.PRIVATE)) continue;
                if (!(type.getKind() == ElementKind.CLASS)) continue;
                if (member.getModifiers().contains(Modifier.STATIC)) {
                    found = true;
                    break;
                }

            }

            if (!found) {
                processingEnv.getMessager().printMessage(
                        Diagnostic.Kind.ERROR,
                        "Class must declare a static method named: '" + method + "'!",
                        element
                );
            }
        }
        return true;

    }
}
