package defpackage;

import android.text.SpannableStringBuilder;
public final class wj3 extends q39 {
    public final byte f0 = 0;
    public final Object g0;

    public wj3(r5c r5cVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = r5cVar;
    }

    @Override
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((rl3) obj).a.getViewOffset();
            default:
                return ((r5c) obj).O.m3;
        }
    }

    public wj3(String str, String str2, rl3 rl3Var) {
        super(str, str2);
        this.g0 = rl3Var;
    }
}
