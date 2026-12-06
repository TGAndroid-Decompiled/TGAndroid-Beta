package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.TextureView;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.PhotoViewer;
public final class ye7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public ye7(s75 s75Var, b75 b75Var, mkc mkcVar, long j) {
        this.a = (byte) 10;
        this.b = s75Var;
        this.e = b75Var;
        this.d = mkcVar;
        this.c = j;
    }

    private final void a() {
        qh7 qh7Var = (qh7) this.b;
        TLObject tLObject = (TLObject) this.d;
        f66 f66Var = (f66) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            qh7Var.k4(groupcall.users, false);
            qh7Var.d4(groupcall.chats, false);
            qe2 qe2Var = new qe2();
            qe2Var.v(qh7Var.getAccountInstance(), j, groupcall);
            qh7Var.f1.k(groupcall.call.id, qe2Var);
            qh7Var.g1.k(j, qe2Var);
            qh7Var.getNotificationCenter().k(yt7.x2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (f66Var != null) {
                f66Var.run();
            }
        }
        qh7Var.o1.remove(Long.valueOf(j));
    }

    private final void b() {
        qh7 qh7Var = (qh7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat M0 = qh7Var.M0(Long.valueOf(this.c));
        if (M0.usernames != null) {
            for (int i = 0; i < M0.usernames.size(); i++) {
                TLRPC.TL_username tL_username = M0.usernames.get(i);
                if (tL_username != null && tL_username.editable) {
                    tL_username.username = str;
                    break;
                }
            }
        }
        ArrayList<TLRPC.TL_username> arrayList = M0.usernames;
        if (arrayList != null && arrayList.size() < 1) {
            M0.username = str;
        } else {
            if (M0.usernames == null) {
                M0.usernames = new ArrayList<>();
            }
            TLRPC.TL_username tL_username2 = new TLRPC.TL_username();
            tL_username2.username = str;
            tL_username2.active = true;
            tL_username2.editable = true;
            M0.usernames.add(0, tL_username2);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(M0);
        qh7Var.getMessagesStorage().o1(null, arrayList2, true, true);
        qh7Var.getNotificationCenter().k(2, 8192);
        runnable.run();
    }

    private final void c() {
        qh7 qh7Var = (qh7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = qh7Var.X;
        qm6 qm6Var = qh7Var.J1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) qm6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                qm6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) qh7Var.U.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                k97 k97Var = (k97) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        k97 k97Var2 = (k97) arrayList2.get(i2);
                        if (k97Var.f1() == k97Var2.f1()) {
                            arrayList4.set(i, k97Var2);
                            if (k97Var2.k.peer_id.channel_id == 0) {
                                k97 k97Var3 = (k97) sparseArray.get(k97Var2.f1());
                                sparseArray.remove(k97Var2.f1());
                                if (k97Var3 != null) {
                                    sparseArray.put(k97Var3.f1(), k97Var3);
                                }
                            }
                            qh7Var.getNotificationCenter().k(yt7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        qh7Var.getNotificationCenter().k(yt7.o0, Long.valueOf(j), arrayList2);
    }

    private final void d() {
        long j = this.c;
        ((gk7) this.b).getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, j);
    }

    private final void e() {
        long j;
        boolean z;
        gk7 gk7Var = (gk7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        qm6 qm6Var = new qm6();
        qm6 qm6Var2 = new qm6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                wb9 d = wb9.d(tL_messageReactions.results.get(i).reaction);
                qm6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                wb9 d2 = wb9.d(tL_messageReactions2.results.get(i2).reaction);
                qm6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            int m = qm6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = qm6Var.j(i3);
            wb9 wb9Var = (wb9) qm6Var.n(i3);
            if (!qm6Var2.d(j2)) {
                if (!gk7Var.getMessagesController().H5(j, wb9Var, false) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < qm6Var2.m(); i4++) {
            long j3 = qm6Var2.j(i4);
            wb9 wb9Var2 = (wb9) qm6Var2.n(i4);
            if (!qm6Var.d(j3)) {
                if (!gk7Var.getMessagesController().H5(j, wb9Var2, true) && !z2) {
                    z = false;
                } else {
                    z = true;
                }
                z2 = z;
            }
        }
        if (z2) {
            if (j != 0) {
                gk7Var.getMessagesController().F5(0L);
            }
            gk7Var.getMessagesController().F5(j);
        }
    }

    private final void f() {
        ((TLRPC.User[]) this.d)[0] = ((gk7) this.b).i0(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void g() {
        gk7 gk7Var = (gk7) this.b;
        gk7Var.getFileLoader().h((ArrayList) this.d);
        gk7Var.getMessagesController().t3((ArrayList) this.e, this.c);
    }

    private final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.h():void");
    }

    private final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.i():void");
    }

    private final void j() {
        ((TLRPC.Chat[]) this.d)[0] = ((gk7) this.b).P(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void k() {
        gk7 gk7Var = (gk7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                gk7Var.V(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    gk7Var.m0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                gk7Var.p(e, true);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    private final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.l():void");
    }

    private final void m() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        String str = (String) this.d;
        ct6 ct6Var = (ct6) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        long j = this.c;
        jcc jccVar = new jcc(photoViewer, str, ct6Var, j);
        if (photoViewer.E2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.D2.getWidth(), photoViewer.D2.getHeight(), Bitmap.Config.ARGB_8888);
            ul.A0(photoViewer.D2, createBitmap, new b58(jccVar, createBitmap, (byte) 20));
            return;
        }
        TextureView textureView = photoViewer.C2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.C2.getHeight());
        if (bitmap == null) {
            jccVar.a(vea.r(ct6Var.I, j, null, true));
        } else {
            jccVar.a(bitmap);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye7.run():void");
    }

    public ye7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public ye7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public ye7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public ye7(TLObject tLObject, qh7 qh7Var, long j, dx5 dx5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = qh7Var;
        this.c = j;
        this.e = dx5Var;
    }
}
