package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.SparseIntArray;
import android.view.View;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.webrtc.EglRenderer;
public final class zg3 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public zg3(Object obj, Object obj2, byte b) {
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
                ((ah3) ((fj2) this.b).c).i.e((edf) this.c);
                return;
            case 1:
                Callable callable = (Callable) this.b;
                nh3 nh3Var = (nh3) ((ae3) this.c).b;
                try {
                    nh3Var.k(callable.call());
                    return;
                } catch (Exception e) {
                    nh3Var.l(e);
                    return;
                }
            case 2:
                ((zm3) this.b).m4((ppb) this.c);
                return;
            case 3:
                zm3 zm3Var = (zm3) this.b;
                dz0[] dz0VarArr = (dz0[]) this.c;
                dz0 dz0Var = dz0VarArr[0];
                if (dz0Var != null) {
                    dz0Var.dismiss();
                    dz0VarArr[0] = null;
                }
                nm.i3(new bk3(zm3Var, (byte) 27), 300L);
                return;
            case 4:
                zm3 zm3Var2 = (zm3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                gj7 messagesController = zm3Var2.getMessagesController();
                if (zm3Var2.b3 == 0 && zm3Var2.d3 == 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                messagesController.c(arrayList, i, -1, null, 0L);
                return;
            case 5:
                CharSequence charSequence = (CharSequence) this.c;
                zm3 zm3Var3 = ((kl3) this.b).a;
                zm3Var3.M2 = null;
                ana anaVar = zm3Var3.L2;
                if (anaVar != null && anaVar.h) {
                    anaVar.e(charSequence, false);
                    return;
                }
                return;
            case 6:
                e[] eVarArr = (e[]) this.c;
                ((yl3) this.b).b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    return;
                }
                eVarArr[0].finishFragment();
                return;
            case 7:
                ArrayList arrayList2 = (ArrayList) this.c;
                zm3 zm3Var4 = ((qm3) this.b).b;
                if (zm3Var4.Q4(zm3Var4.i0[0]) && !zm3Var4.X1) {
                    z = true;
                } else {
                    z = false;
                }
                zm3Var4.c5(true, true);
                zm3Var4.P2();
                if (z && zm3Var4.W1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        hashSet.add(Long.valueOf(((yxb) arrayList2.get(i2)).id));
                    }
                    boolean z3 = false;
                    for (int size = zm3Var4.W1.size() - 1; size >= 0; size--) {
                        yxb yxbVar = (yxb) zm3Var4.W1.get(size);
                        if (!(yxbVar instanceof kyb) && hashSet.contains(Long.valueOf(yxbVar.id)) && zm3Var4.P4(zm3Var4.i0[0], yxbVar)) {
                            zm3Var4.W1.remove(size);
                            z3 = true;
                        }
                    }
                    if (z3) {
                        zm3Var4.i0[0].b(false);
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    long j2 = ((yxb) arrayList2.get(i3)).id;
                    yxb yxbVar2 = (yxb) arrayList2.get(i3);
                    if (!zm3Var4.getMessagesController().z2(j2) && !zm3Var4.getMessagesController().G2(j2)) {
                        j = j2;
                    } else {
                        gj7 messagesController2 = zm3Var4.getMessagesController();
                        xl7 messagesStorage = messagesController2.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.b(new ng2(messagesStorage, j, new cg7(messagesController2, j2), (byte) 5));
                    }
                    zm3Var4.getMessagesController().B3(j, 0L);
                    int i4 = yxbVar2.top_message;
                    zm3Var4.getMessagesController().w3(j, i4, i4, yxbVar2.last_message_date, false, 0L, 0, true, 0);
                }
                return;
            case 8:
                ((qm3) this.b).b((ni7) this.c);
                return;
            case 9:
                qn3 qn3Var = (qn3) this.b;
                TLObject tLObject = (TLObject) this.c;
                nn3 nn3Var = qn3Var.b;
                ArrayList arrayList3 = qn3Var.h;
                int i5 = qn3Var.a;
                if (tLObject instanceof h6d) {
                    h6d h6dVar = (h6d) tLObject;
                    gj7.w1(i5).q4(h6dVar.users, false);
                    xl7.b0(i5).r1(h6dVar.users, null, false, true);
                    arrayList3.addAll(h6dVar.users);
                    String str = h6dVar.next_offset;
                    qn3Var.g = str;
                    if (str == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    qn3Var.e = z2;
                    long currentTimeMillis = System.currentTimeMillis();
                    qn3Var.f = currentTimeMillis;
                    if (!qn3Var.i) {
                        qn3Var.i = true;
                        String str2 = qn3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList4 = new ArrayList();
                        for (int i6 = 0; i6 < arrayList3.size(); i6 = fhg.f(i6, 1, ((qzc) arrayList3.get(i6)).id, arrayList4)) {
                        }
                        xl7 b0 = xl7.b0(i5);
                        b0.a.b(new mg7(qn3Var, b0, arrayList4, currentTimeMillis, str3, (byte) 5));
                    }
                    qn3Var.c = false;
                    nn3Var.run();
                    return;
                }
                qn3Var.g = null;
                qn3Var.e = true;
                qn3Var.c = false;
                nn3Var.run();
                return;
            case 10:
                xo3 xo3Var = (xo3) this.b;
                View view = (View) this.c;
                xo3Var.q0 = false;
                xo3Var.s0 = null;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 11:
                i5a i5aVar = (i5a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i7 = i5aVar.w0;
                ArrayList arrayList5 = i5aVar.O;
                i5aVar.W = 0;
                if (tLObject2 instanceof o7d) {
                    if (!arrayList5.isEmpty()) {
                        arrayList5.clear();
                        i5aVar.f();
                        return;
                    }
                    return;
                } else if (tLObject2 instanceof n7d) {
                    n7d n7dVar = (n7d) tLObject2;
                    gj7.w1(i7).q4(n7dVar.users, true);
                    gj7.w1(i7).j4(n7dVar.chats, true);
                    arrayList5.addAll(n7dVar.peers);
                    i5aVar.f();
                    return;
                } else {
                    return;
                }
            case 12:
                i5a i5aVar2 = (i5a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                i5aVar2.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    xl7.b0(i5aVar2.w0).b.executeFast(sb.toString()).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
            case 13:
                ((dp3) this.b).b((ArrayList) this.c);
                return;
            case 14:
                ((fp3) this.b).d(null, ((yad) this.c).result_text.text);
                return;
            case 15:
                ifb ifbVar = (ifb) this.c;
                xp3[] xp3VarArr = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    ifbVar.a(null, null, true);
                    return;
                }
                return;
            case 16:
                wp3 wp3Var = (wp3) this.c;
                xp3[] xp3VarArr2 = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    wp3Var.a(null, null, true);
                    return;
                }
                return;
            case 17:
                dq3 dq3Var = (dq3) this.b;
                lr3 lr3Var = (lr3) this.c;
                byte[] bArr = new byte[3200];
                while (!dq3Var.d) {
                    int read = dq3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            tg4.b("Dictation: audio read " + read);
                            return;
                        }
                        return;
                    }
                    dq3Var.a(read, bArr);
                    int i8 = read / 2;
                    double d = 0.0d;
                    for (int i9 = 0; i9 < i8; i9++) {
                        int i10 = i9 << 1;
                        double d2 = (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
                        d += d2 * d2;
                    }
                    lr3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i8)))) * 20.0d) - 42.0d) / 30.0d)));
                }
                return;
            case 18:
                ((mq3) this.b).b((gp3) this.c);
                return;
            case 19:
                mq3 mq3Var = (mq3) this.b;
                qr3 qr3Var = (qr3) this.c;
                if (mq3Var.J == qr3Var && mq3Var.r == 1) {
                    qr3Var.o();
                    return;
                }
                return;
            case 20:
                ((mg2) this.b).a((gp3) this.c);
                return;
            case 21:
                nm.h3(new k23((d8f) this.c, Math.min(DictationLid.k(DictationLid.c, (byte[]) this.b, false).length, 960000) / 32, (byte) 4));
                return;
            case 22:
                Runnable runnable = (Runnable) this.c;
                if (!((qr3) this.b).i) {
                    runnable.run();
                    return;
                }
                return;
            case 23:
                ks3 ks3Var = (ks3) this.b;
                js3 js3Var = (js3) this.c;
                ks3Var.g--;
                SparseIntArray sparseIntArray = ks3Var.b;
                int i11 = sparseIntArray.get(js3Var.index) - 1;
                int i12 = js3Var.index;
                if (i11 == 0) {
                    sparseIntArray.delete(i12);
                    ks3Var.c.remove(js3Var);
                    ks3Var.a.add(js3Var);
                    return;
                }
                sparseIntArray.put(i12, i11);
                return;
            case 24:
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(nm.M(26.0f), nm.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                float max = Math.max(createBitmap.getWidth() / decodeFile.getWidth(), createBitmap.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                nm.h3(new zg3((zw3) this.b, decodeFile, (byte) 25));
                return;
            case 25:
                ((zw3) this.b).setImage((Bitmap) this.c);
                return;
            case 26:
                Field field = EditTextBoldCursor.I1;
                ((EditTextBoldCursor) this.b).s0.draw((Canvas) this.c);
                return;
            case 27:
                EglRenderer.a((EglRenderer) this.b, (Runnable) this.c);
                return;
            case 28:
                EglRenderer.d((EglRenderer) this.b, (CountDownLatch) this.c);
                return;
            default:
                rz3 rz3Var = (rz3) this.b;
                yv1 yv1Var = rz3Var.a;
                tcb tcbVar = new tcb(yv1Var.getParentActivity(), rz3Var.a, xa7.o1(((xa7) this.c).k), null, yv1Var.e0, yv1Var.getResourceProvider());
                boolean g8 = yv1Var.g8();
                tcbVar.j0 = g8;
                tcbVar.h = g8;
                yv1Var.showDialog(tcbVar);
                return;
        }
    }
}
