package defpackage;

import android.content.Context;
public final class zp8 implements oef {
    public static final ypb a = t2i.a(new o60((byte) 6));

    @Override
    public final qef a(Context context, xn2 xn2Var, boolean z, ui2 ui2Var) {
        try {
            Class cls = (Class) a.get();
            Object newInstance = cls.getConstructor(null).newInstance(null);
            cls.getMethod("setEnableReplayableCache", Boolean.TYPE).invoke(newInstance, Boolean.FALSE);
            Object invoke = cls.getMethod("build", null).invoke(newInstance, null);
            invoke.getClass();
            return ((oef) invoke).a(context, xn2Var, z, ui2Var);
        } catch (Exception e) {
            throw new hef(e);
        }
    }
}
