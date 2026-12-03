package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class waa implements Runnable {
    public final byte a = 0;
    public final int b;
    public final int c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Serializable h;

    public waa(ej0 ej0Var, Bitmap bitmap, int i, int i2, String str, boolean z) {
        this.e = ej0Var;
        this.f = bitmap;
        this.b = i;
        this.c = i2;
        this.h = str;
        this.d = z;
    }

    @Override
    public final void run() {
        dda ddaVar;
        int i;
        int i2;
        int i3;
        byte b = this.a;
        int i4 = 5;
        int i5 = this.c;
        int i6 = this.b;
        Object obj = this.f;
        Serializable serializable = this.h;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                dda ddaVar2 = (dda) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                ArrayList arrayList = (ArrayList) serializable;
                boolean d5 = u87.d5(message);
                boolean z = this.d;
                if (d5) {
                    i4 = 9;
                } else if (message.quick_reply_shortcut_id == 0 && message.quick_reply_shortcut == null) {
                    i4 = z ? 1 : 0;
                }
                pj7 messagesStorage = ddaVar2.getMessagesStorage();
                long j = message.random_id;
                long C1 = u87.C1(message.peer_id);
                int i7 = this.b;
                messagesStorage.d2(j, C1, Integer.valueOf(i7), message.id, 0, z ? 1 : 0, message.quick_reply_shortcut_id);
                int i8 = i4;
                ddaVar2.getMessagesStorage().l1(arrayList, true, false, false, 0, false, i8, message.quick_reply_shortcut_id);
                if (u87.f3(message)) {
                    long C12 = u87.C1(message.peer_id);
                    ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(Integer.valueOf(message.id));
                    ddaVar2.getMessagesStorage().Q0(C12, arrayList2, false, false, i8, (int) u87.a2(ddaVar2.currentAccount, message, 0));
                    ddaVar2.getMessagesStorage().U1(C12, -C12, arrayList2, null);
                    ddaVar = ddaVar2;
                    pl.e3(new aba(ddaVar, C12, arrayList2, (byte) 0));
                } else {
                    ddaVar = ddaVar2;
                }
                pl.e3(new d31(ddaVar, message, i7, this.c, z));
                return;
            case 1:
                ej0 ej0Var = (ej0) obj2;
                Bitmap bitmap = (Bitmap) obj;
                String str = (String) serializable;
                Paint paint = (Paint) ej0Var.d;
                ?? r1 = ej0Var.b;
                if (bitmap != null && !bitmap.isRecycled()) {
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    int round = (int) Math.round(Math.sqrt(width * 324.0f));
                    int round2 = (int) Math.round(Math.sqrt(324.0f / width));
                    if (i6 != 90 && i6 != 270) {
                        i2 = round2;
                        i = round;
                    } else {
                        i = round2;
                        i2 = round;
                    }
                    int i9 = (r1 == true ? 1 : 0) << 1;
                    Bitmap createBitmap = Bitmap.createBitmap(i9 + i, i9 + i2, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                    int i10 = (r1 == true ? 1 : 0) + round;
                    int i11 = (r1 == true ? 1 : 0) + round2;
                    Rect rect2 = new Rect(r1 == true ? 1 : 0, r1 == true ? 1 : 0, i10, i11);
                    float f = r1 == true ? 1.0f : 0.0f;
                    canvas.translate((i / 2.0f) + f, (i2 / 2.0f) + f);
                    if (i5 == 1) {
                        canvas.scale(-1.0f, 1.0f);
                    } else if (i5 == 2) {
                        canvas.scale(1.0f, -1.0f);
                    }
                    canvas.rotate(i6);
                    float f2 = -(r1 == true ? 1 : 0);
                    ep9.m(round2, 2.0f, f2, f2 - (round / 2.0f), canvas);
                    try {
                        canvas.drawBitmap(bitmap, rect, rect2, (Paint) null);
                    } catch (Exception unused) {
                    }
                    Utilities.stackBlurBitmap(createBitmap, 6);
                    if (r1 > 0) {
                        float f3 = i10;
                        canvas.drawRect(0.0f, 0.0f, f3, f, paint);
                        float f4 = i11;
                        canvas.drawRect(0.0f, f, f, f4, paint);
                        float f5 = i10 + (r1 == true ? 1 : 0);
                        canvas.drawRect(f3, f, f5, f4, paint);
                        canvas.drawRect(0.0f, f4, f5, i11 + (r1 == true ? 1 : 0), paint);
                    }
                    pl.e3(new af7(ej0Var, str, createBitmap, this.d, bitmap, (byte) 2));
                    return;
                }
                return;
            default:
                ArrayList arrayList3 = (ArrayList) serializable;
                ArrayList arrayList4 = (ArrayList) obj;
                cw1 cw1Var = ((st1) obj2).b;
                if (this.d) {
                    i3 = ((e) cw1Var).currentAccount;
                    ah7.s1(i3).Z3.edit().remove("pin_" + cw1Var.l6).commit();
                    cw1Var.gd(0, true);
                } else {
                    cw1Var.getNotificationCenter().k(57, Long.valueOf(cw1Var.l6), arrayList3, Boolean.TRUE, arrayList4, null, 0, Integer.valueOf(i6), Boolean.valueOf(cw1Var.g5));
                }
                if (i5 == cw1Var.R3) {
                    cw1Var.P3 = null;
                    return;
                }
                return;
        }
    }

    public waa(st1 st1Var, boolean z, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.e = st1Var;
        this.d = z;
        this.h = arrayList;
        this.f = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public waa(dda ddaVar, boolean z, TLRPC.Message message, int i, ArrayList arrayList, int i2) {
        this.e = ddaVar;
        this.d = z;
        this.f = message;
        this.b = i;
        this.h = arrayList;
        this.c = i2;
    }
}
