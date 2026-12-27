package defpackage;

import java.util.List;
import java.util.Map;
public interface w96 extends v96 {
    Object call(Object... objArr);

    Object callBy(Map map);

    List getParameters();

    ba6 getReturnType();

    List getTypeParameters();

    ca6 getVisibility();

    boolean isAbstract();

    boolean isFinal();

    boolean isOpen();
}
