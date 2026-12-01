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
public final class z0 extends FrameLayout implements ssb {
    public final int a;
    public final vsb b;
    public int c;
    public boolean d;
    public TL_aicompose.AiComposeTone e;
    public boolean f;
    public final ne0 h;
    public final TextView n;
    public float r;

    public z0(int i, vsb vsbVar, Context context) {
        super(context);
        this.d = true;
        this.a = i;
        this.b = vsbVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        addView(linearLayout, rxe.d(-2, -2.0f, 17, 0.0f, 2.0f, 0.0f, 2.0f));
        ne0 ne0Var = new ne0(context);
        this.h = ne0Var;
        kr7.i(ne0Var);
        linearLayout.addView(ne0Var, rxe.t(24, 24, 49, 0, 4, 0, 0));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        textView.setSingleLine();
        linearLayout.addView(textView, rxe.t(-2, -2, 49, 0, 2, 0, 0));
        c4f.b(this, 0.05f, 1.5f);
        b(true, 0.0f);
    }

    public final void a(String str, CharSequence charSequence, Long l) {
        int i;
        this.f = true;
        ne0 ne0Var = this.h;
        ne0Var.setColorFilter(null);
        ne0Var.setImageDrawable(yw3.g(str));
        this.n.setText(charSequence);
        int i2 = this.a;
        if (ConnectionsManager.getInstance(i2).isTestBackend()) {
            i = 0;
            while (i < 4) {
                if (yfc.h(i).o() && !ConnectionsManager.getInstance(i).isTestBackend()) {
                    break;
                }
                i++;
            }
        }
        i = i2;
        if (l != null) {
            ne0Var.setAnimatedEmojiDrawable(new vl(9, i2, l.longValue()));
        } else if (!TextUtils.isEmpty(str)) {
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
            nv6.d0(i).m0(tL_inputStickerSetShortName, null, false, false, new y0(this, str, (byte) 0));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.G6));
        hashSet.add(Integer.valueOf(zsb.Fi));
        hashSet.add(Integer.valueOf(zsb.i6));
    }

    public final void b(boolean z, float f) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (!z && Math.abs(f - this.r) < 0.01f) {
            return;
        }
        this.r = f;
        int i = zsb.G6;
        vsb vsbVar = this.b;
        int v0 = zsb.v0(i, vsbVar);
        int i2 = zsb.Fi;
        int f2 = yn2.f(f, v0, zsb.v0(i2, vsbVar));
        int f3 = yn2.f(f, zsb.v0(i, vsbVar), zsb.v0(i2, vsbVar));
        if (!this.f) {
            porterDuffColorFilter = new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN);
        } else {
            porterDuffColorFilter = null;
        }
        ne0 ne0Var = this.h;
        ne0Var.setColorFilter(porterDuffColorFilter);
        ne0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        ne0Var.invalidate();
        this.n.setTextColor(f3);
    }

    @Override
    public final void updateColors() {
        int v0;
        b(true, this.r);
        boolean z = this.d;
        vsb vsbVar = this.b;
        if (z) {
            v0 = zsb.p1(0.1f, zsb.v0(zsb.Fi, vsbVar));
        } else {
            v0 = zsb.v0(zsb.i6, vsbVar);
        }
        int i = this.c;
        setBackground(zsb.Y(v0, i, i));
    }
}
