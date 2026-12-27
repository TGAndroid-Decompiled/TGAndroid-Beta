package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
public final class y0 extends FrameLayout implements hrd {
    public final int a;
    public final krd b;
    public int c;
    public boolean d;
    public TL_aicompose.AiComposeTone e;
    public boolean f;
    public final vg0 h;
    public final TextView n;
    public float r;

    public y0(int i, krd krdVar, Context context) {
        super(context);
        this.d = true;
        this.a = i;
        this.b = krdVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        addView(linearLayout, tzg.d(-2, -2.0f, 17, 0.0f, 2.0f, 0.0f, 2.0f));
        vg0 vg0Var = new vg0(context);
        this.h = vg0Var;
        e38.i(vg0Var);
        linearLayout.addView(vg0Var, tzg.t(24, 24, 49, 0, 4, 0, 0));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTypeface(an.o());
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        textView.setSingleLine();
        linearLayout.addView(textView, tzg.t(-2, -2, 49, 0, 2, 0, 0));
        m6h.b(this, 0.05f, 1.5f);
        b(true, 0.0f);
    }

    public final void a(String str, CharSequence charSequence, Long l) {
        int i;
        this.f = true;
        vg0 vg0Var = this.h;
        vg0Var.setColorFilter(null);
        vg0Var.setImageDrawable(p24.g(str));
        this.n.setText(charSequence);
        int i2 = this.a;
        if (ConnectionsManager.getInstance(i2).isTestBackend()) {
            i = 0;
            while (i < 4) {
                if (mfe.h(i).o() && !ConnectionsManager.getInstance(i).isTestBackend()) {
                    break;
                }
                i++;
            }
        }
        i = i2;
        if (l != null) {
            vg0Var.setAnimatedEmojiDrawable(new pn(9, i2, l.longValue()));
        } else if (!TextUtils.isEmpty(str)) {
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
            q57.e0(i).n0(tL_inputStickerSetShortName, null, false, false, new x0(this, str, (byte) 0));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.xi));
        hashSet.add(Integer.valueOf(ord.c6));
    }

    public final void b(boolean z, float f) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (!z && Math.abs(f - this.r) < 0.01f) {
            return;
        }
        this.r = f;
        int i = ord.A6;
        krd krdVar = this.b;
        int u0 = ord.u0(i, krdVar);
        int i2 = ord.xi;
        int f2 = gr2.f(f, u0, ord.u0(i2, krdVar));
        int f3 = gr2.f(f, ord.u0(i, krdVar), ord.u0(i2, krdVar));
        if (!this.f) {
            porterDuffColorFilter = new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN);
        } else {
            porterDuffColorFilter = null;
        }
        vg0 vg0Var = this.h;
        vg0Var.setColorFilter(porterDuffColorFilter);
        vg0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        vg0Var.invalidate();
        this.n.setTextColor(f3);
    }

    @Override
    public final void updateColors() {
        int u0;
        b(true, this.r);
        boolean z = this.d;
        krd krdVar = this.b;
        if (z) {
            u0 = ord.q1(0.1f, ord.u0(ord.xi, krdVar));
        } else {
            u0 = ord.u0(ord.c6, krdVar);
        }
        int i = this.c;
        setBackground(ord.W(u0, i, i));
    }
}
