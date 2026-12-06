package defpackage;

import android.text.TextUtils;
public final class wa3 extends ma {
    public final int c;
    public final int d;
    public final int e;
    public final CharSequence f;
    public final String g;
    public final int h;

    public wa3(int i, int i2, int i3, int i4, CharSequence charSequence, String str) {
        super(2, false);
        this.h = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = charSequence;
        this.g = str;
    }

    public static wa3 b(CharSequence charSequence, String str) {
        return new wa3(-1, 0, 0, 0, charSequence, str);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wa3)) {
            return false;
        }
        wa3 wa3Var = (wa3) obj;
        CharSequence charSequence = wa3Var.f;
        int i = wa3Var.a;
        int i2 = this.a;
        if (i != i2) {
            return false;
        }
        CharSequence charSequence2 = this.f;
        if (i2 != 1 && i2 != 4 && i2 != 3 && i2 != 5) {
            if (i2 != 2) {
                return true;
            }
            if (wa3Var.h != this.h || !TextUtils.equals(charSequence2, charSequence) || wa3Var.d != this.d || wa3Var.e != this.e || wa3Var.c != this.c) {
                return false;
            }
            return true;
        }
        return TextUtils.equals(charSequence2, charSequence);
    }

    public wa3(int i, String str) {
        super(i, false);
        this.f = str;
    }
}
