package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
public final class zn implements Choreographer.FrameCallback {
    public final byte a;
    public final Object b;

    public zn(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void doFrame(long j) {
        boolean z;
        float f;
        float min;
        boolean z2;
        switch (this.a) {
            case 0:
                ao aoVar = (ao) ((uu2) ((n17) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = aoVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    mva mvaVar = (mva) arrayList.get(i);
                    if (mvaVar != null) {
                        kra kraVar = aoVar.a;
                        Long l = (Long) kraVar.get(mvaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                kraVar.remove(mvaVar);
                            }
                        }
                        long j2 = mvaVar.i;
                        if (j2 == 0) {
                            mvaVar.i = uptimeMillis;
                            mvaVar.g(mvaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            mvaVar.i = uptimeMillis;
                            int i2 = (mvaVar.n > Float.MAX_VALUE ? 1 : (mvaVar.n == Float.MAX_VALUE ? 0 : -1));
                            nva nvaVar = mvaVar.m;
                            if (i2 != 0) {
                                double d = nvaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                s1 c = nvaVar.c(mvaVar.b, mvaVar.a, j4);
                                nva nvaVar2 = mvaVar.m;
                                nvaVar2.i = mvaVar.n;
                                mvaVar.n = Float.MAX_VALUE;
                                s1 c2 = nvaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                mvaVar.b = f;
                                mvaVar.a = c2.b;
                            } else {
                                z = true;
                                s1 c3 = nvaVar.c(mvaVar.b, mvaVar.a, j3);
                                f = c3.a;
                                mvaVar.b = f;
                                mvaVar.a = c3.b;
                            }
                            float max = Math.max(f, mvaVar.h);
                            mvaVar.b = max;
                            mvaVar.b = Math.min(max, mvaVar.g);
                            float f2 = mvaVar.a;
                            nva nvaVar3 = mvaVar.m;
                            if (Math.abs(f2) < nvaVar3.e && Math.abs(min - ((float) nvaVar3.i)) < nvaVar3.d) {
                                mvaVar.b = (float) mvaVar.m.i;
                                mvaVar.a = 0.0f;
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            float min2 = Math.min(mvaVar.b, mvaVar.g);
                            mvaVar.b = min2;
                            float max2 = Math.max(min2, mvaVar.h);
                            mvaVar.b = max2;
                            mvaVar.g(max2);
                            if (z2) {
                                mvaVar.e(false);
                            }
                        }
                    }
                }
                if (aoVar.e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    aoVar.e = false;
                }
                if (arrayList.size() > 0) {
                    n17 n17Var = aoVar.d;
                    if (n17Var == null) {
                        n17Var = new n17(aoVar.c);
                        aoVar.d = n17Var;
                    }
                    ((Choreographer) n17Var.c).postFrameCallback((zn) n17Var.d);
                    return;
                }
                return;
            default:
                ctb ctbVar = ((etb) this.b).a;
                if (ctbVar != null) {
                    Handler handler = ctbVar.getHandler();
                    if (handler != null && ctbVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((etb) this.b).a.T) {
                        Choreographer.getInstance().postFrameCallback(this);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
