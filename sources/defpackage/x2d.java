package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class x2d extends chc implements nt7 {
    @Override
    public final void Z(ArrayList arrayList, ahc ahcVar) {
        b95 b95Var = c.D(this.currentAccount).g;
        if (!b95Var.d.isEmpty()) {
            cq1.p(2131742798, null, arrayList);
        }
        ArrayList arrayList2 = b95Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            int i2 = v2d.b;
            rfc L = rfc.L(v2d.class);
            L.H = (TL_wallet.tonConnectSession) obj;
            arrayList.add(L);
        }
        arrayList.add(rfc.D(ag6.M0(2131742747, null)));
    }

    @Override
    public final CharSequence a0() {
        return ag6.M0(2131742748, null);
    }

    @Override
    public final void b0(rfc rfcVar, View view) {
        String M0;
        String str;
        TLRPC.WebDocument webDocument;
        Object obj = rfcVar.H;
        if (obj instanceof TL_wallet.tonConnectSession) {
            TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj;
            Activity parentActivity = getParentActivity();
            hvb resourceProvider = getResourceProvider();
            xx9 xx9Var = new xx9(this, tonconnectsession, (byte) 25);
            LinearLayout l = tg4.l(parentActivity, 1);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            ImageView imageView = new ImageView(parentActivity);
            imageView.setImageResource(2131231247);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i = lvb.i6;
            fg0 f0 = lvb.f0(lvb.v0(i, resourceProvider), 1, -1);
            fwb M = jwb.M(i);
            imageView.setBackground(f0);
            jwb.j(imageView, f0, null, M, resourceProvider);
            int i2 = lvb.G6;
            jwb.s(imageView, i2, resourceProvider, PorterDuff.Mode.SRC_IN);
            x6f.a(imageView);
            frameLayout.addView(imageView, j0f.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
            bf0 bf0Var = new bf0(parentActivity);
            bf0Var.setRoundRadius(pl.M(38.0f));
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                bf0Var.q(lr5.p(q5d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
            }
            frameLayout.addView(bf0Var, j0f.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
            l.addView(frameLayout, j0f.o(-1, -2));
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(pl.o());
            textView.setTextSize(1, 20.0f);
            textView.setGravity(17);
            TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
            if (tonconnectmanifest2 != null) {
                M0 = tonconnectmanifest2.name;
            } else {
                M0 = ag6.M0(2131742750, null);
            }
            textView.setText(M0);
            jwb.X(textView, i2, resourceProvider);
            l.addView(textView, j0f.t(-2, -2, 49, 36, 16, 36, 0));
            TL_wallet.tonConnectManifest tonconnectmanifest3 = tonconnectsession.manifest;
            if (tonconnectmanifest3 != null) {
                str = tonconnectmanifest3.url;
            } else {
                str = null;
            }
            String K0 = pl.K0(str, false);
            if (!TextUtils.isEmpty(K0)) {
                TextView textView2 = new TextView(parentActivity);
                xq8.v(textView2, 1, 14.0f);
                jwb.X(textView2, lvb.Fi, resourceProvider);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) K0);
                textView2.setText(spannableStringBuilder);
                l.addView(textView2, j0f.t(-2, -2, 49, 36, 6, 36, 0));
            }
            TextView textView3 = new TextView(parentActivity);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(ag6.M0(2131742749, null));
            jwb.X(textView3, i2, resourceProvider);
            l.addView(textView3, j0f.t(-2, -2, 49, 36, 16, 36, 28));
            b61 b61Var = new b61(resourceProvider, parentActivity, true);
            b61Var.setRoundRadius(24);
            b61Var.setText(ag6.M0(2131742722, null));
            int i3 = lvb.q7;
            b61Var.setColor(lvb.v0(i3, resourceProvider));
            if (b61Var.getBackground() != null) {
                Drawable background = b61Var.getBackground();
                fwb M2 = jwb.M(i3);
                b61Var.setBackground(background);
                jwb.j(b61Var, background, M2, null, resourceProvider);
            }
            l.addView(b61Var, j0f.t(-1, 44, 1, 16, 0, 16, 16));
            xp7 xp7Var = new xp7(parentActivity, l, resourceProvider);
            xp7Var.show();
            imageView.setOnClickListener(new f85(xp7Var, (byte) 1));
            b61Var.setOnClickListener(new kg(b61Var, xx9Var, xp7Var, resourceProvider, (byte) 22));
        }
    }

    @Override
    public final boolean c0(rfc rfcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.x1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    public final void d0(TL_wallet.tonConnectSession tonconnectsession, fkc fkcVar) {
        b95 b95Var = c.D(this.currentAccount).g;
        b95Var.getClass();
        pl.e3(new ai4((Object) b95Var, (Object) tonconnectsession, (Object) fkcVar, (byte) 14));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa waVar;
        if (i == rt7.e4 && (waVar = this.a) != null) {
            waVar.g3.O(true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, rt7.e4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, rt7.e4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}
