package defpackage;

import android.content.Context;
public final class wv8 implements qzc {
    public static final oyb a = wmf.a(new f70((byte) 6));

    @Override
    public final szc a(Context context, rq2 rq2Var, boolean z, nl2 nl2Var) {
        try {
            Class cls = (Class) a.get();
            Object newInstance = cls.getConstructor(null).newInstance(null);
            cls.getMethod("setEnableReplayableCache", Boolean.TYPE).invoke(newInstance, Boolean.FALSE);
            Object invoke = cls.getMethod("build", null).invoke(newInstance, null);
            invoke.getClass();
            return ((qzc) invoke).a(context, rq2Var, z, nl2Var);
        } catch (Exception e) {
            throw new jzc(e);
        }
    }
}
