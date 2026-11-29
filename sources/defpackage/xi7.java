package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Binder;
import android.os.DeadObjectException;
import android.os.Parcel;
import android.os.PersistableBundle;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Callable;
public final class xi7 implements Callable {
    public final byte a;
    public final Object b;

    public xi7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object call() {
        boolean z;
        ggd ggdVar;
        int i;
        String str;
        gj0 gj0Var;
        gj0 gj0Var2;
        boolean z2;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13 = true;
        switch (this.a) {
            case 0:
                oy oyVar = (oy) this.b;
                oyVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    oyVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        oyVar.c.set(true);
                        throw th;
                    } finally {
                        oyVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((kt) ((ShortcutInfoCompatSaverImpl) this.b).b.values()).iterator();
                while (true) {
                    nt ntVar = (nt) it;
                    if (ntVar.hasNext()) {
                        cna cnaVar = ((ina) ntVar.next()).c;
                        ?? obj = new Object();
                        obj.a = cnaVar.a;
                        obj.b = cnaVar.b;
                        Intent[] intentArr = cnaVar.c;
                        obj.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                        obj.d = cnaVar.d;
                        obj.e = cnaVar.e;
                        obj.f = cnaVar.f;
                        obj.g = cnaVar.g;
                        obj.h = cnaVar.h;
                        obj.k = cnaVar.k;
                        obj.l = cnaVar.l;
                        obj.m = cnaVar.m;
                        k98[] k98VarArr = cnaVar.i;
                        if (k98VarArr != null) {
                            obj.i = (k98[]) Arrays.copyOf(k98VarArr, k98VarArr.length);
                        }
                        if (cnaVar.j != null) {
                            obj.j = new HashSet(cnaVar.j);
                        }
                        PersistableBundle persistableBundle = cnaVar.n;
                        if (persistableBundle != null) {
                            obj.n = persistableBundle;
                        }
                        if (!TextUtils.isEmpty(obj.e)) {
                            Intent[] intentArr2 = obj.c;
                            if (intentArr2 != null && intentArr2.length != 0) {
                                arrayList.add(obj);
                            }
                        } else {
                            no5.i("Shortcut must have a non-empty label");
                            return null;
                        }
                    } else {
                        return arrayList;
                    }
                }
                no5.i("Shortcut must have an intent");
                return null;
            case 2:
                return BitmapFactory.decodeFile(((ina) this.b).b);
            case 3:
                wkd wkdVar = (wkd) this.b;
                vi0 vi0Var = wkdVar.d;
                synchronized (vi0Var.a) {
                    if (vi0Var.b != 3) {
                        if (vi0Var.b == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        synchronized (vi0Var.a) {
                            ggdVar = vi0Var.i;
                        }
                        vi0 vi0Var2 = wkdVar.d;
                        if (ggdVar == null) {
                            vi0Var2.k(0);
                            gj0 gj0Var3 = qrd.h;
                            vi0Var2.j(107, gj0Var3);
                            wkdVar.c(gj0Var3);
                        } else {
                            String packageName = vi0Var2.g.getPackageName();
                            int i3 = 25;
                            int i4 = 3;
                            int i5 = 25;
                            while (true) {
                                if (i5 >= 3) {
                                    try {
                                        vfd vfdVar = (vfd) ggdVar;
                                        Parcel X = vfdVar.X();
                                        X.writeInt(i5);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = vfdVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            xod.g("BillingClient", "highestLevelSupportedForSubs: " + i5);
                                            i4 = readInt;
                                        } else {
                                            i5--;
                                            i4 = readInt;
                                        }
                                    } catch (Exception e) {
                                        xod.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z14 = e instanceof DeadObjectException;
                                        if (z14) {
                                            i = 91;
                                        } else if (e instanceof RemoteException) {
                                            i = 90;
                                        } else if (e instanceof SecurityException) {
                                            i = 92;
                                        } else {
                                            i = 42;
                                        }
                                        if (um8.c(i, 42)) {
                                            str = yqd.a(e);
                                        } else {
                                            str = null;
                                        }
                                        wkdVar.d.k(0);
                                        if (z14) {
                                            gj0Var = qrd.h;
                                        } else {
                                            gj0Var = qrd.f;
                                        }
                                        wkdVar.b(gj0Var, i, str, z);
                                        if (z14) {
                                            gj0Var2 = qrd.h;
                                        } else {
                                            gj0Var2 = qrd.f;
                                        }
                                        wkdVar.c(gj0Var2);
                                    }
                                } else {
                                    i5 = 0;
                                }
                            }
                            if (i5 >= 3) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            vi0Var2.k = z2;
                            if (i5 < 3) {
                                xod.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i2 = 9;
                            } else {
                                i2 = 1;
                            }
                            while (true) {
                                if (i3 >= 3) {
                                    vfd vfdVar2 = (vfd) ggdVar;
                                    Parcel X2 = vfdVar2.X();
                                    X2.writeInt(i3);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = vfdVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        vi0Var2.l = i3;
                                        xod.g("BillingClient", "mHighestLevelSupportedForInApp: " + i3);
                                        i4 = readInt2;
                                    } else {
                                        i3--;
                                        i4 = readInt2;
                                    }
                                }
                            }
                            int i6 = vi0Var2.l;
                            vi0Var2.l = i6;
                            if (i6 >= 26) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            vi0Var2.w = z3;
                            if (i6 >= 24) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            vi0Var2.v = z4;
                            if (i6 >= 21) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            vi0Var2.u = z5;
                            if (i6 >= 20) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            vi0Var2.t = z6;
                            if (i6 >= 19) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            vi0Var2.s = z7;
                            if (i6 >= 17) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            vi0Var2.r = z8;
                            if (i6 >= 16) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            vi0Var2.q = z9;
                            if (i6 >= 15) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            vi0Var2.p = z10;
                            if (i6 >= 14) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            vi0Var2.o = z11;
                            if (i6 >= 9) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            vi0Var2.n = z12;
                            if (i6 < 6) {
                                z13 = false;
                            }
                            vi0Var2.m = z13;
                            if (i6 < 3) {
                                xod.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i2 = 36;
                            }
                            vi0.p(vi0Var2, i4);
                            if (i4 != 0) {
                                gj0 gj0Var4 = qrd.a;
                                wkdVar.b(gj0Var4, i2, null, z);
                                wkdVar.c(gj0Var4);
                            } else {
                                try {
                                    Long a = wkdVar.a(z);
                                    if (z) {
                                        npe s = fqe.s();
                                        s.b();
                                        fqe.r((fqe) s.b, 6);
                                        vye r = dze.r();
                                        r.c(false);
                                        r.d();
                                        if (a != null) {
                                            long longValue = a.longValue();
                                            r.b();
                                            dze.p((dze) r.b, longValue);
                                        }
                                        vi0 vi0Var3 = wkdVar.d;
                                        s.b();
                                        fqe.q((fqe) s.b, (dze) r.a());
                                        vi0Var3.i((fqe) s.a());
                                    } else {
                                        oxe p = zxe.p();
                                        mqe s2 = fre.s();
                                        s2.b();
                                        fre.r((fre) s2.b, 0);
                                        p.b();
                                        zxe.n((zxe) p.b, (fre) s2.a());
                                        if (a != null) {
                                            long longValue2 = a.longValue();
                                            p.b();
                                            zxe.o((zxe) p.b, longValue2);
                                        }
                                        wkdVar.d.h.y((zxe) p.a());
                                    }
                                } catch (Throwable th2) {
                                    xod.i("BillingClient", "Unable to log.", th2);
                                }
                                wkdVar.c(qrd.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return s46.c.a(((s5f) this.b).g);
            case 6:
                return s46.c.a(((f9f) this.b).g);
            case 7:
                return s46.c.a(((zbf) this.b).g);
            case 8:
                return s46.c.a(((glf) this.b).a);
            default:
                return s46.c.a(((rmf) this.b).g);
        }
    }
}
