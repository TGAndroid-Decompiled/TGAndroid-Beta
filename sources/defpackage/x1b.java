package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class x1b implements RequestDelegate {
    public final byte a;
    public final z1b b;

    public x1b(z1b z1bVar, byte b) {
        this.a = b;
        this.b = z1bVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final z1b z1bVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        z1b z1bVar2 = z1bVar;
                        switch (b2) {
                            case 0:
                                long j = z1bVar2.b;
                                int i = z1bVar2.a;
                                ArrayList arrayList = z1bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    z1bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (z1bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            a2b a2bVar = new a2b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            a2bVar.c = true;
                                            a2bVar.d = i3;
                                            z1bVar2.h.put(Integer.valueOf(i3), a2bVar);
                                        }
                                    }
                                    z1bVar2.d = true;
                                    z1bVar2.c = false;
                                    or7.f(i).k(233, Long.valueOf(j), z1bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    z1bVar2.j();
                                    z1bVar2.d = true;
                                    z1bVar2.c = false;
                                    or7.f(i).k(233, Long.valueOf(j), z1bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = z1bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        z1bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = z1bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        z1bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                z1bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            case 1:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        z1b z1bVar2 = z1bVar;
                        switch (b2) {
                            case 0:
                                long j = z1bVar2.b;
                                int i = z1bVar2.a;
                                ArrayList arrayList = z1bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    z1bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (z1bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            a2b a2bVar = new a2b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            a2bVar.c = true;
                                            a2bVar.d = i3;
                                            z1bVar2.h.put(Integer.valueOf(i3), a2bVar);
                                        }
                                    }
                                    z1bVar2.d = true;
                                    z1bVar2.c = false;
                                    or7.f(i).k(233, Long.valueOf(j), z1bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    z1bVar2.j();
                                    z1bVar2.d = true;
                                    z1bVar2.c = false;
                                    or7.f(i).k(233, Long.valueOf(j), z1bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = z1bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        z1bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = z1bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        z1bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                z1bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            default:
                z1bVar.getClass();
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        z1b z1bVar2 = z1bVar;
                        switch (b2) {
                            case 0:
                                long j = z1bVar2.b;
                                int i = z1bVar2.a;
                                ArrayList arrayList = z1bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    z1bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (z1bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            a2b a2bVar = new a2b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            a2bVar.c = true;
                                            a2bVar.d = i3;
                                            z1bVar2.h.put(Integer.valueOf(i3), a2bVar);
                                        }
                                    }
                                    z1bVar2.d = true;
                                    z1bVar2.c = false;
                                    or7.f(i).k(233, Long.valueOf(j), z1bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    z1bVar2.j();
                                    z1bVar2.d = true;
                                    z1bVar2.c = false;
                                    or7.f(i).k(233, Long.valueOf(j), z1bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = z1bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        z1bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = z1bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        z1bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                z1bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
