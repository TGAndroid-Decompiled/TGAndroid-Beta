package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
public final class woa extends blb implements gu4 {
    public final byte a;
    public Object b;
    public final yoa c;

    public woa(yoa yoaVar, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = yoaVar;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        yoa yoaVar = this.c;
        switch (b) {
            case 0:
                woa woaVar = new woa(yoaVar, dy2Var, (byte) 0);
                woaVar.b = obj;
                return woaVar;
            default:
                woa woaVar2 = new woa(yoaVar, dy2Var, (byte) 1);
                woaVar2.b = obj;
                return woaVar2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        lec lecVar = lec.a;
        mea meaVar = (mea) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
            case 0:
                return ((woa) create(meaVar, dy2Var)).invokeSuspend(lecVar);
            default:
                return ((woa) create(meaVar, dy2Var)).invokeSuspend(lecVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z;
        qea qeaVar;
        a28 a28Var;
        byte b = this.a;
        yoa yoaVar = this.c;
        switch (b) {
            case 0:
                m3f.b(obj);
                yoaVar.d.getClass();
                return mea.a((mea) this.b, null, wwb.a(), null, 5);
            default:
                m3f.b(obj);
                mea meaVar = (mea) this.b;
                dt8 dt8Var = yoaVar.f;
                boolean d = yoaVar.d(meaVar);
                Map map = meaVar.c;
                if (map != null) {
                    dt8Var.getClass();
                    z = false;
                    if (!dt8Var.f) {
                        ArrayList c = t4.c(dt8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = c.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = c.get(i);
                            i++;
                            ft8 ft8Var = (ft8) obj2;
                            bt8 bt8Var = (bt8) map.get(ft8Var.a);
                            if (bt8Var != null) {
                                a28Var = new a28(ft8Var, bt8Var);
                            } else {
                                a28Var = null;
                            }
                            if (a28Var != null) {
                                arrayList.add(a28Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                a28 a28Var2 = (a28) obj3;
                                ft8 ft8Var2 = (ft8) a28Var2.a;
                                bt8 bt8Var2 = (bt8) a28Var2.b;
                                boolean a = uu5.a(dt8Var.a(), ft8Var2.a);
                                int i3 = ft8Var2.b;
                                if (a) {
                                    if (i3 == bt8Var2.a && uu5.a((String) dt8Var.d.getValue(), bt8Var2.b)) {
                                    }
                                } else if (i3 != bt8Var2.a) {
                                }
                            }
                        }
                        z = true;
                    }
                    if (z) {
                        Log.d("FirebaseSessions", "Cold app start detected");
                    }
                } else {
                    Log.d("FirebaseSessions", "No process data map");
                    z = true;
                }
                boolean c2 = yoaVar.c(meaVar);
                if (z) {
                    map = dt8Var.b(g44.a);
                } else if (c2) {
                    map = dt8Var.b(map);
                }
                if (z) {
                    qeaVar = null;
                } else {
                    qeaVar = meaVar.a;
                }
                if (!d && !z) {
                    if (c2) {
                        return mea.a(meaVar, null, null, dt8Var.b(map), 3);
                    }
                    return meaVar;
                }
                qea a2 = yoaVar.b.a(qeaVar);
                wea weaVar = yoaVar.c;
                k0e.b(jke.a(weaVar.e), new uea(weaVar, a2, null));
                dt8Var.f = true;
                return new mea(a2, null, map);
        }
    }
}
