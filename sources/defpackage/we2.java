package defpackage;

import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class we2 {
    public final boolean a;
    public final ImageReceiver b;
    public final ld0 c;
    public final RectF d;
    public final v61 e;
    public StaticLayout f;
    public StaticLayout g;
    public StaticLayout h;
    public boolean i;
    public int j;
    public w2a k;
    public int l;
    public um6 m;
    public boolean n;
    public final float[] o;
    public final bf2 p;

    public we2(bf2 bf2Var, boolean z) {
        this.p = bf2Var;
        ImageReceiver imageReceiver = new ImageReceiver(bf2Var);
        this.b = imageReceiver;
        this.c = new ld0((f6c) null);
        this.d = new RectF();
        this.e = new v61(bf2Var);
        this.o = new float[8];
        this.a = z;
        imageReceiver.p0(cm.M(16.0f) / 2);
        if (bf2Var.R0) {
            imageReceiver.H();
        }
    }

    public final void a(String str, TLObject tLObject, CharSequence charSequence, TextPaint textPaint, CharSequence charSequence2, int i) {
        boolean z;
        int M;
        int i2;
        int i3;
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.UserProfilePhoto userProfilePhoto;
        int M2 = i - cm.M(22.0f);
        this.j = cm.M(16.0f);
        StaticLayout a3 = bf2.a3(M2, bf2.oe, str);
        this.f = a3;
        if (a3 != null) {
            int M3 = cm.M(4.0f) + bf2.N1(a3);
            M2 -= M3;
            this.j = le9.w(6.0f, M3, this.j);
        }
        int i4 = 0;
        if (tLObject != null && (!(tLObject instanceof TLRPC.User) ? !(!(tLObject instanceof TLRPC.Chat) || (chatPhoto = ((TLRPC.Chat) tLObject).photo) == null || chatPhoto.photo_small == null) : !((userProfilePhoto = ((TLRPC.User) tLObject).photo) == null || userProfilePhoto.photo_small == null))) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
        StaticLayout staticLayout = null;
        ImageReceiver imageReceiver = this.b;
        if (z) {
            ld0 ld0Var = this.c;
            ld0Var.o(tLObject);
            imageReceiver.T(tLObject, ld0Var, null);
            M2 -= cm.M(21.0f);
            int i5 = this.j;
            if (this.f == null) {
                i3 = cm.M(6.0f);
            } else {
                i3 = 0;
            }
            this.j = le9.w(21.0f, i3, i5);
        } else {
            imageReceiver.f();
        }
        SpannableStringBuilder V3 = bf2.V3(charSequence2);
        int i6 = i / 2;
        if (V3 == null) {
            M = 0;
        } else {
            M = cm.M(4.0f) + Math.min(i6, (int) Math.ceil(bf2.pe.measureText(V3, 0, V3.length())));
        }
        StaticLayout a32 = bf2.a3(M2 - M, textPaint, charSequence);
        this.g = a32;
        if (a32 != null) {
            int M4 = cm.M(4.0f) + bf2.N1(a32);
            M2 -= M4;
            int i7 = this.j;
            if (this.f == null && !this.i) {
                i2 = cm.M(6.0f);
            } else {
                i2 = 0;
            }
            this.j = i2 + M4 + i7;
        }
        if (M2 > cm.M(24.0f)) {
            TextPaint textPaint2 = bf2.pe;
            if (this.p.Q6 == null) {
                M2 = Math.min(i6, M2);
            }
            staticLayout = bf2.a3(M2, textPaint2, V3);
        }
        this.h = staticLayout;
        if (staticLayout != null) {
            int i8 = this.j;
            if (this.f == null && !this.i && this.g == null) {
                i4 = cm.M(6.0f);
            }
            this.j = bf2.N1(this.h) + i4 + i8;
        } else if (this.g == null && this.f == null) {
        } else {
            this.j -= cm.M(4.0f);
        }
    }
}
