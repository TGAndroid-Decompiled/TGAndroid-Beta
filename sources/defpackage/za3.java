package defpackage;

import android.text.TextUtils;
public final class za3 extends ma {
    public final int c;
    public final int d;
    public final int e;
    public final CharSequence f;
    public final String g;
    public final int h;

    public za3(int i, int i2, int i3, int i4, CharSequence charSequence, String str) {
        super(2, false);
        this.h = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = charSequence;
        this.g = str;
    }

    public static za3 b(CharSequence charSequence, String str) {
        return new za3(-1, 0, 0, 0, charSequence, str);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof za3)) {
            return false;
        }
        za3 za3Var = (za3) obj;
        CharSequence charSequence = za3Var.f;
        int i = za3Var.a;
        int i2 = this.a;
        if (i != i2) {
            return false;
        }
        CharSequence charSequence2 = this.f;
        if (i2 != 1 && i2 != 4 && i2 != 3 && i2 != 5) {
            if (i2 != 2) {
                return true;
            }
            if (za3Var.h != this.h || !TextUtils.equals(charSequence2, charSequence) || za3Var.d != this.d || za3Var.e != this.e || za3Var.c != this.c) {
                return false;
            }
            return true;
        }
        return TextUtils.equals(charSequence2, charSequence);
    }

    public za3(int i, String str) {
        super(i, false);
        this.f = str;
    }
}
