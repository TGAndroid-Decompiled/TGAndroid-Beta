package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class zza implements RequestDelegate {
    public final byte a;
    public final b0b b;

    public zza(b0b b0bVar, byte b) {
        this.a = b;
        this.b = b0bVar;
    }

    @Override
    public final void run(final TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        final b0b b0bVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        b0b b0bVar2 = b0bVar;
                        switch (b2) {
                            case 0:
                                long j = b0bVar2.b;
                                int i = b0bVar2.a;
                                ArrayList arrayList = b0bVar2.e;
                                if (tLObject2 instanceof brd) {
                                    arrayList.clear();
                                    arrayList.addAll(((brd) tLObject2).collections);
                                    b0bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        kxc kxcVar = (kxc) obj;
                                        if (b0bVar2.e(kxcVar.collection_id) == null) {
                                            c0b c0bVar = new c0b(i, j, false);
                                            int i3 = kxcVar.collection_id;
                                            c0bVar.c = true;
                                            c0bVar.d = i3;
                                            b0bVar2.h.put(Integer.valueOf(i3), c0bVar);
                                        }
                                    }
                                    b0bVar2.d = true;
                                    b0bVar2.c = false;
                                    ws7.f(i).k(238, Long.valueOf(j), b0bVar2);
                                    return;
                                } else if (tLObject2 instanceof crd) {
                                    b0bVar2.j();
                                    b0bVar2.d = true;
                                    b0bVar2.c = false;
                                    ws7.f(i).k(238, Long.valueOf(j), b0bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof kxc) {
                                    kxc kxcVar2 = (kxc) tLObject2;
                                    int f = b0bVar2.f(kxcVar2.collection_id);
                                    if (f >= 0) {
                                        b0bVar2.e.set(f, kxcVar2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof kxc) {
                                    kxc kxcVar3 = (kxc) tLObject2;
                                    int f2 = b0bVar2.f(kxcVar3.collection_id);
                                    if (f2 >= 0) {
                                        b0bVar2.e.set(f2, kxcVar3);
                                        return;
                                    }
                                    return;
                                }
                                b0bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            case 1:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        b0b b0bVar2 = b0bVar;
                        switch (b2) {
                            case 0:
                                long j = b0bVar2.b;
                                int i = b0bVar2.a;
                                ArrayList arrayList = b0bVar2.e;
                                if (tLObject2 instanceof brd) {
                                    arrayList.clear();
                                    arrayList.addAll(((brd) tLObject2).collections);
                                    b0bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        kxc kxcVar = (kxc) obj;
                                        if (b0bVar2.e(kxcVar.collection_id) == null) {
                                            c0b c0bVar = new c0b(i, j, false);
                                            int i3 = kxcVar.collection_id;
                                            c0bVar.c = true;
                                            c0bVar.d = i3;
                                            b0bVar2.h.put(Integer.valueOf(i3), c0bVar);
                                        }
                                    }
                                    b0bVar2.d = true;
                                    b0bVar2.c = false;
                                    ws7.f(i).k(238, Long.valueOf(j), b0bVar2);
                                    return;
                                } else if (tLObject2 instanceof crd) {
                                    b0bVar2.j();
                                    b0bVar2.d = true;
                                    b0bVar2.c = false;
                                    ws7.f(i).k(238, Long.valueOf(j), b0bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof kxc) {
                                    kxc kxcVar2 = (kxc) tLObject2;
                                    int f = b0bVar2.f(kxcVar2.collection_id);
                                    if (f >= 0) {
                                        b0bVar2.e.set(f, kxcVar2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof kxc) {
                                    kxc kxcVar3 = (kxc) tLObject2;
                                    int f2 = b0bVar2.f(kxcVar3.collection_id);
                                    if (f2 >= 0) {
                                        b0bVar2.e.set(f2, kxcVar3);
                                        return;
                                    }
                                    return;
                                }
                                b0bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            default:
                b0bVar.getClass();
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        b0b b0bVar2 = b0bVar;
                        switch (b2) {
                            case 0:
                                long j = b0bVar2.b;
                                int i = b0bVar2.a;
                                ArrayList arrayList = b0bVar2.e;
                                if (tLObject2 instanceof brd) {
                                    arrayList.clear();
                                    arrayList.addAll(((brd) tLObject2).collections);
                                    b0bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        kxc kxcVar = (kxc) obj;
                                        if (b0bVar2.e(kxcVar.collection_id) == null) {
                                            c0b c0bVar = new c0b(i, j, false);
                                            int i3 = kxcVar.collection_id;
                                            c0bVar.c = true;
                                            c0bVar.d = i3;
                                            b0bVar2.h.put(Integer.valueOf(i3), c0bVar);
                                        }
                                    }
                                    b0bVar2.d = true;
                                    b0bVar2.c = false;
                                    ws7.f(i).k(238, Long.valueOf(j), b0bVar2);
                                    return;
                                } else if (tLObject2 instanceof crd) {
                                    b0bVar2.j();
                                    b0bVar2.d = true;
                                    b0bVar2.c = false;
                                    ws7.f(i).k(238, Long.valueOf(j), b0bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof kxc) {
                                    kxc kxcVar2 = (kxc) tLObject2;
                                    int f = b0bVar2.f(kxcVar2.collection_id);
                                    if (f >= 0) {
                                        b0bVar2.e.set(f, kxcVar2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof kxc) {
                                    kxc kxcVar3 = (kxc) tLObject2;
                                    int f2 = b0bVar2.f(kxcVar3.collection_id);
                                    if (f2 >= 0) {
                                        b0bVar2.e.set(f2, kxcVar3);
                                        return;
                                    }
                                    return;
                                }
                                b0bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
