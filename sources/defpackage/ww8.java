package defpackage;

import android.content.Context;
public final class ww8 implements c1d {
    public static final vzb a = eof.a(new f70((byte) 6));

    @Override
    public final e1d a(Context context, tq2 tq2Var, boolean z, pl2 pl2Var) {
        try {
            Class cls = (Class) a.get();
            Object newInstance = cls.getConstructor(null).newInstance(null);
            cls.getMethod("setEnableReplayableCache", Boolean.TYPE).invoke(newInstance, Boolean.FALSE);
            Object invoke = cls.getMethod("build", null).invoke(newInstance, null);
            invoke.getClass();
            return ((c1d) invoke).a(context, tq2Var, z, pl2Var);
        } catch (Exception e) {
            throw new v0d(e);
        }
    }
}
