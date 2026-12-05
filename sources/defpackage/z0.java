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
public final class z0 extends FrameLayout implements evb {
    public final int a;
    public final hvb b;
    public int c;
    public boolean d;
    public TL_aicompose.AiComposeTone e;
    public boolean f;
    public final bf0 h;
    public final TextView n;
    public float r;

    public z0(int i, hvb hvbVar, Context context) {
        super(context);
        this.d = true;
        this.a = i;
        this.b = hvbVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        addView(linearLayout, j0f.d(-2, -2.0f, 17, 0.0f, 2.0f, 0.0f, 2.0f));
        bf0 bf0Var = new bf0(context);
        this.h = bf0Var;
        rt7.i(bf0Var);
        linearLayout.addView(bf0Var, j0f.t(24, 24, 49, 0, 4, 0, 0));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        textView.setSingleLine();
        linearLayout.addView(textView, j0f.t(-2, -2, 49, 0, 2, 0, 0));
        x6f.b(this, 0.05f, 1.5f);
        b(true, 0.0f);
    }

    public final void a(String str, CharSequence charSequence, Long l) {
        int i;
        this.f = true;
        bf0 bf0Var = this.h;
        bf0Var.setColorFilter(null);
        bf0Var.setImageDrawable(ux3.g(str));
        this.n.setText(charSequence);
        int i2 = this.a;
        if (ConnectionsManager.getInstance(i2).isTestBackend()) {
            i = 0;
            while (i < 4) {
                if (nic.h(i).o() && !ConnectionsManager.getInstance(i).isTestBackend()) {
                    break;
                }
                i++;
            }
        }
        i = i2;
        if (l != null) {
            bf0Var.setAnimatedEmojiDrawable(new em(9, i2, l.longValue()));
        } else if (!TextUtils.isEmpty(str)) {
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
            sw6.d0(i).m0(tL_inputStickerSetShortName, null, false, false, new y0(this, str, (byte) 0));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.Fi));
        hashSet.add(Integer.valueOf(lvb.i6));
    }

    public final void b(boolean z, float f) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (!z && Math.abs(f - this.r) < 0.01f) {
            return;
        }
        this.r = f;
        int i = lvb.G6;
        hvb hvbVar = this.b;
        int v0 = lvb.v0(i, hvbVar);
        int i2 = lvb.Fi;
        int f2 = mo2.f(f, v0, lvb.v0(i2, hvbVar));
        int f3 = mo2.f(f, lvb.v0(i, hvbVar), lvb.v0(i2, hvbVar));
        if (!this.f) {
            porterDuffColorFilter = new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN);
        } else {
            porterDuffColorFilter = null;
        }
        bf0 bf0Var = this.h;
        bf0Var.setColorFilter(porterDuffColorFilter);
        bf0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        bf0Var.invalidate();
        this.n.setTextColor(f3);
    }

    @Override
    public final void updateColors() {
        int v0;
        b(true, this.r);
        boolean z = this.d;
        hvb hvbVar = this.b;
        if (z) {
            v0 = lvb.p1(0.1f, lvb.v0(lvb.Fi, hvbVar));
        } else {
            v0 = lvb.v0(lvb.i6, hvbVar);
        }
        int i = this.c;
        setBackground(lvb.Y(v0, i, i));
    }
}
