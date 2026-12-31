package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
public final class wb6 extends t2a {
    public final byte d;
    public final View e;

    public wb6(View view, byte b) {
        this.d = b;
        this.e = view;
    }

    @Override
    public final boolean a() {
        if (i() > 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b() {
        if (i() < h()) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(boolean z) {
        int i;
        int max;
        switch (this.d) {
            case 0:
                i = 5;
                break;
            default:
                i = 1;
                break;
        }
        if (z) {
            i *= -1;
        }
        int min = Math.min(h(), Math.max(0, i() + i));
        switch (this.d) {
            case 0:
                v2a v2aVar = ((yb6) this.e).h;
                float f = min / 100.0f;
                v2aVar.y.n(true, f);
                v2aVar.setProgress(f);
                return;
            case 1:
                if (((mi8) this.e).s.n8 > 0 && (max = Math.max(0, Math.min(((mi8) this.e).s.n8 - 1, min))) != ((mi8) this.e).s.m8) {
                    mi8 mi8Var = (mi8) this.e;
                    mi8Var.r = mi8Var.s.m8;
                    ((mi8) this.e).s.m8 = max;
                    ((mi8) this.e).s.M();
                    ((mi8) this.e).invalidate();
                    int i2 = ((mi8) this.e).s.m8;
                    mi8 mi8Var2 = (mi8) this.e;
                    if (i2 != mi8Var2.r) {
                        mi8Var2.s.y1(1);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((fqa) this.e).setOption(min);
                return;
        }
    }

    @Override
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(rf6.M0(2131754730, "AccDescrVideoQuality"));
                if (((mi8) this.e).s.n8 > 0) {
                    sb.append(", ");
                    sb.append(((mi8) this.e).s.m8 + 1);
                    sb.append(" / ");
                    sb.append(((mi8) this.e).s.n8);
                }
                sb.append(", ");
                sb.append(((mi8) this.e).h);
                sb.append(" – ");
                sb.append(((mi8) this.e).n);
                return sb.toString();
            case 2:
                fqa fqaVar = (fqa) this.e;
                int i = fqaVar.M;
                String[] strArr = fqaVar.J;
                if (i < strArr.length) {
                    return strArr[i];
                }
                return null;
            default:
                return super.d();
        }
    }

    @Override
    public final void e(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.d) {
            case 0:
                super.e(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setEnabled(true);
                return;
            default:
                super.e(view, accessibilityNodeInfo);
                return;
        }
    }

    public final int h() {
        switch (this.d) {
            case 0:
                return 100;
            case 1:
                return Math.max(0, ((mi8) this.e).s.n8 - 1);
            default:
                return ((fqa) this.e).J.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return a3i.c();
            case 1:
                return ((mi8) this.e).s.m8;
            default:
                return ((fqa) this.e).M;
        }
    }

    @Override
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(rf6.M0(2131748504, null));
                sb.append(", ");
                int c = a3i.c();
                if (c <= 0) {
                    sb.append(rf6.M0(2131748512, null));
                } else if (c >= 100) {
                    sb.append(rf6.M0(2131748511, null));
                } else {
                    sb.append(rf6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((yb6) this.e).setContentDescription(sb);
                return;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                return;
        }
    }
}
