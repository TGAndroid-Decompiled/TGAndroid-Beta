package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.webrtc.EglRenderer;
public final class ye3 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ye3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        int i;
        boolean z;
        long j;
        boolean z2;
        Bitmap createBitmap;
        switch (this.a) {
            case 0:
                ((ze3) ((si2) this.b).c).i.a((ijc) this.c);
                return;
            case 1:
                Callable callable = (Callable) this.b;
                mf3 mf3Var = (mf3) ((jcd) this.c).b;
                try {
                    mf3Var.k(callable.call());
                    return;
                } catch (Exception e) {
                    mf3Var.l(e);
                    return;
                }
            case 2:
                ((bl3) this.b).e4((TLRPC.TL_attachMenuBot) this.c);
                return;
            case 3:
                bl3 bl3Var = (bl3) this.b;
                my0[] my0VarArr = (my0[]) this.c;
                my0 my0Var = my0VarArr[0];
                if (my0Var != null) {
                    my0Var.dismiss();
                    my0VarArr[0] = null;
                }
                hm.d3(new ai3(bl3Var, (byte) 27), 300L);
                return;
            case 4:
                bl3 bl3Var2 = (bl3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ye7 messagesController = bl3Var2.getMessagesController();
                if (bl3Var2.Y2 == 0 && bl3Var2.a3 == 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                messagesController.c(arrayList, i, -1, null, 0L);
                return;
            case 5:
                CharSequence charSequence = (CharSequence) this.c;
                bl3 bl3Var3 = ((jj3) this.b).a;
                bl3Var3.J2 = null;
                mha mhaVar = bl3Var3.I2;
                if (mhaVar != null && mhaVar.h) {
                    mhaVar.e(charSequence, false);
                    return;
                }
                return;
            case 6:
                e[] eVarArr = (e[]) this.c;
                ((xj3) this.b).b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    return;
                }
                eVarArr[0].finishFragment();
                return;
            case 7:
                ArrayList arrayList2 = (ArrayList) this.c;
                bl3 bl3Var4 = ((rk3) this.b).b;
                if (bl3Var4.I4(bl3Var4.f0[0]) && !bl3Var4.U1) {
                    z = true;
                } else {
                    z = false;
                }
                bl3Var4.U4(true, true);
                bl3Var4.I2();
                if (z && bl3Var4.T1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList2.get(i2)).id));
                    }
                    boolean z3 = false;
                    for (int size = bl3Var4.T1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) bl3Var4.T1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && bl3Var4.H4(bl3Var4.f0[0], dialog)) {
                            bl3Var4.T1.remove(size);
                            z3 = true;
                        }
                    }
                    if (z3) {
                        bl3Var4.f0[0].b(false);
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    long j2 = ((TLRPC.Dialog) arrayList2.get(i3)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (!bl3Var4.getMessagesController().w2(j2) && !bl3Var4.getMessagesController().D2(j2)) {
                        j = j2;
                    } else {
                        ye7 messagesController2 = bl3Var4.getMessagesController();
                        nh7 messagesStorage = messagesController2.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.c(new ag2(messagesStorage, j, new cc7(messagesController2, j2), (byte) 5));
                    }
                    bl3Var4.getMessagesController().x3(j, 0L);
                    int i4 = dialog2.top_message;
                    bl3Var4.getMessagesController().s3(j, i4, i4, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                return;
            case 8:
                ((rk3) this.b).c((ee7) this.c);
                return;
            case 9:
                sl3 sl3Var = (sl3) this.b;
                TLObject tLObject = (TLObject) this.c;
                ol3 ol3Var = sl3Var.b;
                ArrayList arrayList3 = sl3Var.h;
                int i5 = sl3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    ye7.t1(i5).k4(popularappbots.users, false);
                    nh7.a0(i5).n1(popularappbots.users, null, false, true);
                    arrayList3.addAll(popularappbots.users);
                    String str = popularappbots.next_offset;
                    sl3Var.g = str;
                    if (str == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sl3Var.e = z2;
                    long currentTimeMillis = System.currentTimeMillis();
                    sl3Var.f = currentTimeMillis;
                    if (!sl3Var.i) {
                        sl3Var.i = true;
                        String str2 = sl3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList4 = new ArrayList();
                        for (int i6 = 0; i6 < arrayList3.size(); i6 = m2f.c(i6, 1, ((TLRPC.User) arrayList3.get(i6)).id, arrayList4)) {
                        }
                        nh7 a0 = nh7.a0(i5);
                        a0.a.c(new ic7(sl3Var, a0, arrayList4, currentTimeMillis, str3, (byte) 5));
                    }
                    sl3Var.c = false;
                    ol3Var.run();
                    return;
                }
                sl3Var.g = null;
                sl3Var.e = true;
                sl3Var.c = false;
                ol3Var.run();
                return;
            case 10:
                an3 an3Var = (an3) this.b;
                View view = (View) this.c;
                an3Var.n0 = false;
                an3Var.p0 = null;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 11:
                a0a a0aVar = (a0a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i7 = a0aVar.t0;
                ArrayList arrayList5 = a0aVar.L;
                a0aVar.T = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList5.isEmpty()) {
                        arrayList5.clear();
                        a0aVar.f();
                        return;
                    }
                    return;
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    ye7.t1(i7).k4(tL_contacts_sponsoredPeers.users, true);
                    ye7.t1(i7).d4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList5.addAll(tL_contacts_sponsoredPeers.peers);
                    a0aVar.f();
                    return;
                } else {
                    return;
                }
            case 12:
                a0a a0aVar2 = (a0a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                a0aVar2.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    nh7.a0(a0aVar2.t0).b.executeFast(sb.toString()).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            case 13:
                ((gn3) this.b).b((ArrayList) this.c);
                return;
            case 14:
                ((in3) this.b).c(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                return;
            case 15:
                tn3 tn3Var = (tn3) this.c;
                un3[] un3VarArr = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    tn3Var.a(null, null, true);
                    return;
                }
                return;
            case 16:
                hab habVar = (hab) this.c;
                un3[] un3VarArr2 = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    habVar.a(null, null, true);
                    return;
                }
                return;
            case 17:
                zn3 zn3Var = (zn3) this.b;
                ep3 ep3Var = (ep3) this.c;
                byte[] bArr = new byte[3200];
                while (!zn3Var.d) {
                    int read = zn3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            Log.d("Dictation", "audio read " + read);
                            return;
                        }
                        return;
                    }
                    zn3Var.a(read, bArr);
                    int i8 = read / 2;
                    double d = 0.0d;
                    for (int i9 = 0; i9 < i8; i9++) {
                        int i10 = i9 << 1;
                        double d2 = (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
                        d += d2 * d2;
                    }
                    ep3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i8)))) * 20.0d) - 42.0d) / 30.0d)));
                }
                return;
            case 18:
                ((io3) this.b).c((jn3) this.c);
                return;
            case 19:
                io3 io3Var = (io3) this.b;
                jp3 jp3Var = (jp3) this.c;
                if (io3Var.G == jp3Var && io3Var.r == 1) {
                    jp3Var.l();
                    return;
                }
                return;
            case 20:
                ((zf2) this.b).a((jn3) this.c);
                return;
            case 21:
                hm.c3(new om3((ox1) this.c, DictationLid.k((byte[]) this.b).length / 32, (byte) 2));
                return;
            case 22:
                Runnable runnable = (Runnable) this.c;
                if (!((jp3) this.b).h) {
                    runnable.run();
                    return;
                }
                return;
            case 23:
                cq3 cq3Var = (cq3) this.b;
                bq3 bq3Var = (bq3) this.c;
                cq3Var.g--;
                SparseIntArray sparseIntArray = cq3Var.b;
                int i11 = sparseIntArray.get(bq3Var.index) - 1;
                int i12 = bq3Var.index;
                if (i11 == 0) {
                    sparseIntArray.delete(i12);
                    cq3Var.c.remove(bq3Var);
                    cq3Var.a.add(bq3Var);
                    return;
                }
                sparseIntArray.put(i12, i11);
                return;
            case 24:
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(hm.L(26.0f), hm.L(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                float max = Math.max(createBitmap.getWidth() / decodeFile.getWidth(), createBitmap.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                hm.c3(new ye3((tu3) this.b, decodeFile, (byte) 25));
                return;
            case 25:
                ((tu3) this.b).setImage((Bitmap) this.c);
                return;
            case 26:
                Field field = EditTextBoldCursor.F1;
                ((EditTextBoldCursor) this.b).p0.draw((Canvas) this.c);
                return;
            case 27:
                EglRenderer.a((EglRenderer) this.b, (Runnable) this.c);
                return;
            case 28:
                EglRenderer.d((EglRenderer) this.b, (CountDownLatch) this.c);
                return;
            default:
                yw3 yw3Var = (yw3) this.b;
                zv1 zv1Var = yw3Var.a;
                p7b p7bVar = new p7b(zv1Var.getParentActivity(), yw3Var.a, s67.j1(((s67) this.c).k), null, zv1Var.a0, zv1Var.getResourceProvider());
                boolean Y7 = zv1Var.Y7();
                p7bVar.i0 = Y7;
                p7bVar.n = Y7;
                zv1Var.showDialog(p7bVar);
                return;
        }
    }
}
