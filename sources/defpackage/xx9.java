package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.ThemeActivity;
public final class xx9 implements glc {
    public final byte a;
    public final Object b;

    public xx9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        float f;
        float f2;
        String K;
        String concat;
        String str;
        byte b;
        CharSequence V;
        bic bicVar;
        byte b2 = this.a;
        float f3 = -0.07f;
        float f4 = 0.25f;
        TLRPC.User user = null;
        TL_account.TL_birthday tL_birthday = null;
        boolean z = false;
        int i = 0;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                cy9 cy9Var = (cy9) obj2;
                if (((Boolean) obj).booleanValue() && !cy9Var.w) {
                    cy9Var.n = true;
                    cy9Var.R = true;
                    cy9Var.E(false);
                    sf6.N = cy9Var;
                    cy9Var.S = NativeInstance.createVideoCapturer(cy9Var.Q, cy9Var.R ? 1 : 0);
                    cy9Var.M();
                    cy9Var.I();
                    cy9Var.n();
                    dv7.f(cy9Var.e).k(178, Long.valueOf(cy9Var.f.id));
                    return;
                }
                return;
            case 1:
                zkc zkcVar = (zkc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                if (nwb.I.o()) {
                    f4 = 0.04f;
                }
                bm.i(colorMatrix, f4);
                if (nwb.I.o()) {
                    f = -0.04f;
                } else {
                    f = -0.07f;
                }
                bm.h(colorMatrix, f);
                Bitmap l = bm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                if (nwb.I.o()) {
                    f2 = 2.0f;
                } else {
                    f2 = 3.0f;
                }
                colorMatrix2.setSaturation(f2);
                if (!nwb.I.o()) {
                    if (nwb.I.o()) {
                        f3 = -0.2f;
                    }
                    bm.h(colorMatrix2, f3);
                }
                Bitmap l2 = bm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                zkcVar.a(l, l2);
                return;
            case 2:
                q9a q9aVar = (q9a) obj2;
                Long l3 = (Long) obj;
                q9aVar.u2 = false;
                if (l3 != null) {
                    user = xi7.s1(q9aVar.a).X1(l3);
                }
                q9aVar.t2 = user;
                if (user == null) {
                    z = true;
                }
                q9aVar.v2 = z;
                if (user != null) {
                    q9aVar.W0();
                    return;
                }
                return;
            case 3:
                HashMap hashMap = ((laa) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 4:
                xba xbaVar = (xba) obj;
                eca ecaVar = ((bca) obj2).e;
                while (true) {
                    ArrayList arrayList = ecaVar.H;
                    if (i < arrayList.size()) {
                        if (xbaVar != arrayList.get(i)) {
                            ((xba) arrayList.get(i)).getClass();
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 5:
                go0.j(((yca) obj2).getContext(), (TLRPC.TL_error) obj);
                return;
            case 6:
                tja tjaVar = (tja) obj2;
                jl9 jl9Var = (jl9) obj;
                tjaVar.T = null;
                if (tjaVar.getParentActivity() != null) {
                    tjaVar.k0(jl9Var);
                    return;
                }
                return;
            case 7:
                qza qzaVar = (qza) obj2;
                Integer num = (Integer) obj;
                qzaVar.Z1.g();
                qzaVar.b2.O(true);
                return;
            case 8:
                s1b s1bVar = (s1b) obj2;
                s1bVar.s = new Matrix();
                s1bVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                s1bVar.r = bitmapShader;
                Paint paint = s1bVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                bm.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                return;
            case 9:
                o3b o3bVar = (o3b) obj2;
                Boolean bool = (Boolean) obj;
                boolean e = be6.e(131072);
                if (o3bVar.e != e) {
                    o3bVar.e = e;
                    o3bVar.invalidate();
                    return;
                }
                return;
            case 10:
                ((s5b) obj2).T((TL_stars.StarGifts) obj);
                return;
            case 11:
                ((Boolean) obj).getClass();
                ((vy0) obj2).dismiss();
                return;
            case 12:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z2 = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (z2) {
                        if (i2 <= 0) {
                            concat = kh6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
                        } else {
                            concat = kh6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(kh6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
                        }
                        textView.setText(concat);
                        return;
                    }
                    int i3 = starGift.availability_total;
                    if (i2 <= 0) {
                        K = kh6.H(',', "Gift2Availability2ValueNone", i3);
                    } else {
                        K = kh6.K("Gift2Availability4Value", i2, ',', kh6.E(i3, ','));
                    }
                    textView.setText(K);
                    return;
                }
                return;
            case 13:
                ((StickersActivity) obj2).q0((View) obj);
                return;
            case 14:
                pfb pfbVar = (pfb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                pfbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    pfbVar.m = true;
                    pfbVar.l = str;
                    pfbVar.f = TextUtils.isEmpty(str);
                    View view = pfbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = pfbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                xgb xgbVar = (xgb) obj2;
                xgbVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                xgbVar.s = paint2;
                Bitmap bitmap2 = xgbVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                xgbVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                if (nwb.I.o()) {
                    f4 = 0.08f;
                }
                bm.i(colorMatrix4, f4);
                if (nwb.I.o()) {
                    f3 = -0.02f;
                }
                bm.h(colorMatrix4, f3);
                xgbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                xgbVar.w = new Matrix();
                return;
            case 16:
                ehb ehbVar = (ehb) obj2;
                zb6 zb6Var = (zb6) obj;
                if (zb6Var == null) {
                    ehbVar.U0();
                    return;
                }
                ehbVar.f2 = zb6Var.e;
                ehbVar.e2 = zb6Var.f;
                return;
            case 17:
                ((bib) obj2).n.a0.x1 = ((Integer) obj).intValue();
                return;
            case 18:
                ((gjb) obj2).h((glc) obj);
                return;
            case 19:
                inb inbVar = (inb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = inbVar.a;
                TLRPC.UserFull Y1 = xi7.s1(i4).Y1(njc.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    ml7.a0(i4).m2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new ov8(inbVar, Y1, tL_birthday, (byte) 26), 1024);
                xi7.s1(i4).j2();
                xi7.s1(i4).w4(0L, "BIRTHDAY_SETUP");
                dv7.f(i4).k(110, new Object[0]);
                return;
            case 20:
                ((ThemeActivity) obj2).B0((TL_account.contentSettings) obj);
                return;
            case 21:
                ((ts1) obj2).E(((Integer) obj).intValue());
                return;
            case 22:
                ((f8c) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                return;
            case 23:
                gic gicVar = (gic) obj2;
                gicVar.h3.R(gicVar.U((View) obj), gicVar.l3);
                return;
            case 24:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((etc) obj2).v(true);
                return;
            case 25:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                return;
            case 26:
                ((mwc) ((uga) obj2).e).m(obj);
                return;
            case 27:
                bm.f3(new gwc((t1d) obj2, (TLRPC.UserFull) obj, (byte) 17));
                return;
            case 28:
                w1d w1dVar = (w1d) obj2;
                if (((Integer) obj).intValue() == 0) {
                    b = 12;
                } else {
                    b = 24;
                }
                if (w1dVar.a != b) {
                    w1dVar.a = b;
                    w1dVar.Z(w1dVar.getParentActivity());
                    w1dVar.d0();
                    ic6 ic6Var = w1dVar.h;
                    if (w1dVar.s != null) {
                        V = kh6.V(null, null, 2131742676, Integer.valueOf(b));
                    } else {
                        V = kh6.V(null, null, 2131742674, Integer.valueOf(b));
                    }
                    ic6Var.setText(V);
                    return;
                }
                return;
            default:
                p6d p6dVar = (p6d) obj2;
                p6dVar.r = ((ArrayList) obj).size();
                za zaVar = p6dVar.a;
                if (zaVar != null && (bicVar = zaVar.h3) != null && zaVar.H) {
                    bicVar.O(true);
                    return;
                }
                return;
        }
    }
}
