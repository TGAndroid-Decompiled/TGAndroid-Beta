package defpackage;

import android.content.Context;
import androidx.media3.effect.SingleInputVideoGraph$Factory;
import java.util.concurrent.Executor;
public final class wp7 implements cbf {
    public final byte a;
    public final saf b;

    public wp7() {
        this.a = (byte) 1;
        this.b = new Object();
    }

    @Override
    public final ebf a(Context context, wn2 wn2Var, dbf dbfVar, Executor executor, long j, boolean z) {
        byte b = this.a;
        saf safVar = this.b;
        switch (b) {
            case 0:
                return new xp7(context, (ug3) safVar, wn2Var, dbfVar, executor, z);
            default:
                try {
                    return ((cbf) SingleInputVideoGraph$Factory.class.getConstructor(saf.class).newInstance((ho8) safVar)).a(context, wn2Var, dbfVar, executor, j, z);
                } catch (Exception e) {
                    t6a.q(e);
                    return null;
                }
        }
    }

    public wp7(ug3 ug3Var) {
        this.a = (byte) 0;
        this.b = ug3Var;
    }
}
