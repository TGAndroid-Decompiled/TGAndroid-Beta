package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.Surface;
import android.view.View;
import java.util.ArrayList;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_getSavedStarGift;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class ys1 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;

    public ys1(int i, int i2, String str, String str2) {
        this.a = (byte) 3;
        this.b = i;
        this.d = str;
        this.e = str2;
        this.c = i2;
    }

    @Override
    public final void run() {
        int i;
        int[] iArr;
        ss5 ss5Var;
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        int i6 = -1;
        int i7 = 0;
        switch (this.a) {
            case 0:
                ((wx1) this.d).didReceivedNotification(this.b, this.c, (Object[]) this.e);
                return;
            case 1:
                int i8 = this.b;
                int i9 = this.c;
                qh7 messageObject = ((do1) this.e).getMessageObject();
                wx1 wx1Var = ((yv1) this.d).a.U;
                int i1 = messageObject.i1();
                if (qh7.E0(messageObject.k) == wx1Var.h7) {
                    i = 1;
                } else {
                    i = 0;
                }
                wx1Var.Bb(i8, i1, true, i, true, 0, Integer.valueOf(i9), null, null);
                return;
            case 2:
                dg2 dg2Var = (dg2) this.e;
                int i10 = this.b;
                int i11 = this.c;
                wx1 wx1Var2 = ((gx1) this.d).a;
                if (wx1Var2.T1 != null) {
                    dg2Var.getLocationInWindow(new int[2]);
                    wx1Var2.T1.setTranslationY(bs1.h(520.0f, iArr[1] - ss5Var.getTop(), i10));
                    wx1Var2.T1.q(0.0f, (-cn.M(16.0f)) + iArr[0] + i11);
                    wx1Var2.T1.y();
                    return;
                }
                return;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(this.b, (String) this.d, (String) this.e, this.c);
                return;
            case 4:
                final cq3 cq3Var = (cq3) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                int i12 = this.b;
                int i13 = this.c;
                dq3 dq3Var = cq3Var.h;
                eq3 eq3Var = cq3Var.i;
                ArrayList arrayList = eq3Var.W1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i14 = dialog.pinnedNum;
                    eq3Var.b1 = null;
                    dq3Var.a.invalidate();
                    int M0 = dq3Var.c.M0();
                    if (M0 == i12 - 1) {
                        dq3Var.c.m(M0).requestLayout();
                    }
                    if (eq3Var.getMessagesController().K2(dialog.id, false)) {
                        eq3Var.getMessagesController().k2();
                        dq3Var.y.D();
                        dq3Var.b(true);
                        return;
                    }
                    cq7 messagesController = eq3Var.getMessagesController();
                    long j = dialog.id;
                    if (eq3Var.b3 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    int b = messagesController.b(i2, -1, j);
                    if (b != 2 || i13 != 0) {
                        dq3Var.y.D();
                        dq3Var.b(true);
                    }
                    if (eq3Var.b3 == 0) {
                        if (b == 2) {
                            boolean z = xwa.m1;
                            if (z) {
                                xwa.m1 = !z;
                                SharedPreferences.Editor edit = cq7.g1().edit();
                                edit.putBoolean("archiveHidden", xwa.m1);
                                edit.apply();
                            }
                            dq3Var.y.D();
                            if (i13 == 0) {
                                eq3Var.c5(true, true);
                                dq3Var.b(true);
                                eq3Var.P2();
                            } else {
                                dq3Var.b(true);
                                if (!xwa.m1 && dq3Var.c.K0() == 0) {
                                    eq3Var.j2 = true;
                                    aq3 aq3Var = dq3Var.a;
                                    if (xwa.l1) {
                                        f = 76.0f;
                                    } else {
                                        f = 70.0f;
                                    }
                                    aq3Var.C0(0, -cn.M(f), null);
                                }
                            }
                            i4 = ((e) eq3Var).currentAccount;
                            eq3Var.W1.add(0, (TLRPC.Dialog) eq3Var.v3(i4, dq3Var.s, eq3Var.b3, false).get(0));
                            dq3Var.b(true);
                            cn.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b2 = r2;
                                    cq3 cq3Var2 = cq3Var;
                                    switch (b2) {
                                        case 0:
                                            cq3Var2.i.c5(false, true);
                                            return;
                                        default:
                                            cq3Var2.i.c5(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        } else if (b == 1) {
                            vo9 N = dq3Var.a.N(0);
                            if (N != null) {
                                View view = N.a;
                                if (view instanceof am3) {
                                    am3 am3Var = (am3) view;
                                    if (am3Var.d2.n == 2) {
                                        am3Var.e2 = true;
                                        am3Var.f2 = 0.0f;
                                        d7c.s1.P(true, 0.0f);
                                        d7c.s1.start();
                                        am3Var.invalidate();
                                    }
                                }
                            }
                            cn.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b2 = r2;
                                    cq3 cq3Var2 = cq3Var;
                                    switch (b2) {
                                        case 0:
                                            cq3Var2.i.c5(false, true);
                                            return;
                                        default:
                                            cq3Var2.i.c5(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        }
                        SharedPreferences g1 = cq7.g1();
                        if (g1.getBoolean("archivehint_l", false) || xwa.m1) {
                            i7 = 1;
                        }
                        if (i7 == 0) {
                            g1.edit().putBoolean("archivehint_l", true).commit();
                        }
                        UndoView D3 = eq3Var.D3();
                        if (D3 != null) {
                            long j2 = dialog.id;
                            if (i7 != 0) {
                                i3 = 2;
                            } else {
                                i3 = 3;
                            }
                            D3.l(j2, i3, null, new gs7(cq3Var, dialog, i14, (byte) 19));
                        }
                    }
                    if (eq3Var.b3 != 0 && eq3Var.W1.isEmpty()) {
                        dq3Var.a.setEmptyView(null);
                        dq3Var.x.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                int i15 = this.b;
                int i16 = this.c;
                yd4 yd4Var = ((sd4) this.d).a;
                Surface surface = new Surface((SurfaceTexture) this.e);
                yd4Var.t1(surface);
                yd4Var.U = surface;
                yd4Var.g1(i15, i16);
                return;
            case 6:
                String str = (String) this.e;
                int i17 = this.b;
                int i18 = this.c;
                sz5 sz5Var = ((cz5) this.d).b;
                if (i17 != 1) {
                    sz5Var.s.b(new wy5(sz5Var, str, (byte) 2));
                }
                v28.f(i18).k(146, str, Integer.valueOf(i17));
                return;
            case 7:
                cq7 cq7Var = (cq7) this.d;
                int i19 = this.b;
                int i20 = this.c;
                cq7Var.n1.clear();
                cq7Var.u1.clear();
                qs7 messagesStorage = cq7Var.getMessagesStorage();
                messagesStorage.I();
                cq7Var.G4(true, messagesStorage.w, ((TLRPC.updates_Difference) this.e).pts, i19, i20);
                cq7Var.S1().p();
                return;
            case 8:
                lp7 lp7Var = (lp7) this.d;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) this.e;
                int i21 = this.b;
                int i22 = this.c;
                lp7Var.h.p4(photos_photos.users, false);
                lp7Var.d(i21, i22, photos_photos);
                return;
            case 9:
                lp7 lp7Var2 = (lp7) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) this.e;
                int i23 = this.b;
                int i24 = this.c;
                cq7 cq7Var2 = lp7Var2.h;
                cq7Var2.p4(messages_messages.users, false);
                cq7Var2.i4(messages_messages.chats, false);
                TLRPC.TL_photos_photos tL_photos_photos = new TLRPC.TL_photos_photos();
                tL_photos_photos.count = messages_messages.count;
                int i25 = 0;
                while (i7 < messages_messages.messages.size()) {
                    TLRPC.MessageAction messageAction = messages_messages.messages.get(i7).action;
                    if (messageAction != null) {
                        TLRPC.Photo photo = messageAction.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            tL_photos_photos.photos.add(photo);
                            i7++;
                        }
                    }
                    i25++;
                    i7++;
                }
                if (i23 == 0 && messages_messages.messages.size() >= messages_messages.count) {
                    tL_photos_photos.count -= i25;
                }
                lp7Var2.d(i23, i24, tL_photos_photos);
                return;
            case 10:
                qs7 qs7Var = (qs7) this.d;
                int i26 = this.b;
                int i27 = this.c;
                byte[] bArr = (byte[]) this.e;
                try {
                    SQLitePreparedStatement executeFast = qs7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
                    executeFast.bindInteger(1, i26);
                    executeFast.bindInteger(2, i27);
                    if (bArr != null) {
                        i5 = bArr.length;
                    } else {
                        i5 = 1;
                    }
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(i5);
                    if (bArr != null) {
                        nativeByteBuffer.writeBytes(bArr);
                    }
                    executeFast.bindByteBuffer(3, nativeByteBuffer);
                    executeFast.step();
                    executeFast.dispose();
                    nativeByteBuffer.reuse();
                    return;
                } catch (Exception e) {
                    qs7Var.p(e, true);
                    return;
                }
            case 11:
                v28 v28Var = (v28) this.d;
                int i28 = this.b;
                int i29 = this.c;
                v28Var.l((Object[]) this.e, i28, false);
                v28Var.q.remove(i29);
                return;
            case 12:
                String str2 = (String) this.d;
                int i30 = this.b;
                ut9 ut9Var = (ut9) this.e;
                int i31 = this.c;
                TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                tL_inputSavedStarGiftSlug.slug = str2;
                TLMethod_payments_getSavedStarGift tLMethod_payments_getSavedStarGift = new TLMethod_payments_getSavedStarGift();
                tLMethod_payments_getSavedStarGift.stargift.add(tL_inputSavedStarGiftSlug);
                ConnectionsManager.getInstance(i30).sendRequest(tLMethod_payments_getSavedStarGift, new qm7(ut9Var, i31, i30, str2, (byte) 2));
                return;
            default:
                nbc nbcVar = (nbc) this.d;
                int i32 = this.b;
                int i33 = this.c;
                Bitmap bitmap = (Bitmap) this.e;
                if (i32 != nbcVar.j) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        return;
                    }
                    return;
                }
                nbcVar.k = -1;
                if (bitmap == null) {
                    nbcVar.h.put(i33, true);
                    nbcVar.a.invalidate();
                    return;
                }
                if (nbcVar.g.size() >= nbcVar.i) {
                    SparseArray sparseArray = nbcVar.g;
                    while (i7 < sparseArray.size()) {
                        if (i6 < 0 || Math.abs(sparseArray.keyAt(i7) - i33) > Math.abs(sparseArray.keyAt(i6) - i33)) {
                            i6 = i7;
                        }
                        i7++;
                    }
                    if (i6 >= 0) {
                        sparseArray.removeAt(i6);
                        Bitmap bitmap2 = ((mbc) sparseArray.valueAt(i6)).a;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                    }
                }
                ?? obj = new Object();
                obj.a = bitmap;
                obj.b = SystemClock.uptimeMillis();
                nbcVar.g.put(i33, obj);
                nbcVar.a.invalidate();
                return;
        }
    }

    public ys1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public ys1(Object obj, int i, Object obj2, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = i2;
    }

    public ys1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
