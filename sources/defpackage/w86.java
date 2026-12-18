package defpackage;

import java.util.List;
import java.util.Map;
public interface w86 extends v86 {
    Object call(Object... objArr);

    Object callBy(Map map);

    List getParameters();

    b96 getReturnType();

    List getTypeParameters();

    c96 getVisibility();

    boolean isAbstract();

    boolean isFinal();

    boolean isOpen();
}
