package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class yt6 implements RequestDelegate {
    public final byte a = 0;
    public final tze b;
    public final long c;
    public final boolean d;
    public final uze e;
    public final Runnable f;
    public final Object g;
    public final Cloneable h;
    public final Serializable i;

    public yt6(cw6 cw6Var, tze tzeVar, long j, bm6 bm6Var, boolean z, uze uzeVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = cw6Var;
        this.b = tzeVar;
        this.c = j;
        this.h = bm6Var;
        this.d = z;
        this.e = uzeVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Serializable serializable = this.i;
        uze uzeVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        tze tzeVar = this.b;
        Object obj = this.g;
        switch (b) {
            case 0:
                cw6 cw6Var = (cw6) obj;
                bm6 bm6Var = (bm6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                uze.a(tzeVar);
                if (jxbVar == null) {
                    pnd pndVar = (pnd) tLObject;
                    int i = 0;
                    while (true) {
                        int size = pndVar.messages.size();
                        ArrayList<fac> arrayList = pndVar.messages;
                        long j = this.c;
                        if (i < size) {
                            fac facVar = arrayList.get(i);
                            if (facVar.dialog_id == 0) {
                                facVar.dialog_id = j;
                            }
                            i++;
                        } else {
                            sq5.T(arrayList);
                            cw6Var.o(pndVar.messages, bm6Var, pndVar.users, pndVar.chats, j, false);
                            cw6Var.getMessagesStorage().s1(pndVar.users, pndVar.chats, true, true);
                            cw6Var.Y1(bm6Var, pndVar.messages, z);
                        }
                    }
                } else {
                    uze.c(uzeVar, "messages.getMessages error: " + jxbVar.code + " " + jxbVar.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    pm.h3(runnable);
                    return;
                }
                return;
            default:
                e9b e9bVar = (e9b) obj;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) serializable;
                int i2 = e9bVar.a;
                uze.a(tzeVar);
                if (tLObject != null) {
                    itd itdVar = (itd) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        z77 z77Var = (z77) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = itdVar.stories.size();
                            long j2 = this.c;
                            if (i4 < size2) {
                                if (itdVar.stories.get(i4).id == e9b.d(z77Var)) {
                                    e9b.a(i2, j2, z77Var, itdVar.stories.get(i4));
                                } else {
                                    i4++;
                                }
                            } else {
                                e0d e0dVar = new e0d();
                                e0dVar.id = e9b.d(z77Var);
                                e9b.a(i2, j2, z77Var, e0dVar);
                            }
                        }
                        if (z) {
                            e9bVar.b.a.b(new q8b(e9bVar, arrayList2, (byte) 3));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (jxbVar != null) {
                        uze.c(uzeVar, "fillMessagesWithStories: getStoriesByID error " + jxbVar.code + " " + jxbVar.text);
                    }
                }
                int i5 = iArr[c] - 1;
                iArr[c] = i5;
                if (i5 == 0) {
                    runnable.run();
                    return;
                }
                return;
        }
    }

    public yt6(e9b e9bVar, tze tzeVar, ArrayList arrayList, long j, boolean z, uze uzeVar, int[] iArr, Runnable runnable) {
        this.g = e9bVar;
        this.b = tzeVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = uzeVar;
        this.i = iArr;
        this.f = runnable;
    }
}
