package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
public final class y08 extends e {
    public static final double[][][] h = {new double[][]{new double[]{48.8584d, 2.2945d}, new double[]{41.8902d, 12.4922d}, new double[]{41.0082d, 28.9784d}, new double[]{30.0444d, 31.2357d}, new double[]{-23.5505d, -46.6333d}, new double[]{-33.8568d, 151.2153d}, new double[]{18.922d, 72.8347d}, new double[]{19.4326d, -99.1332d}}, new double[][]{new double[]{40.4168d, -3.7038d}, new double[]{52.2297d, 21.0122d}, new double[]{37.5665d, 126.978d}, new double[]{13.7563d, 100.5018d}, new double[]{-34.6037d, -58.3816d}, new double[]{6.5244d, 3.3792d}, new double[]{43.6532d, -79.3832d}, new double[]{35.6892d, 51.389d}}, new double[][]{new double[]{59.3293d, 18.0686d}, new double[]{50.0755d, 14.4378d}, new double[]{1.3521d, 103.8198d}, new double[]{-1.2921d, 36.8219d}, new double[]{4.711d, -74.0721d}, new double[]{34.0522d, -118.2437d}, new double[]{31.2304d, 121.4737d}, new double[]{33.8938d, 35.5018d}}};
    public static int n;
    public static final Object[][] r;
    public e18 a;
    public ImageView b;
    public bs6 c;
    public boolean d;
    public String e;
    public final w08 f;

    static {
        Object[] objArr = {"World", Double.valueOf(20.0d), Double.valueOf(0.0d), Float.valueOf(1.2f)};
        Double valueOf = Double.valueOf(55.7539d);
        Double valueOf2 = Double.valueOf(37.6208d);
        Float valueOf3 = Float.valueOf(12.0f);
        Object[] objArr2 = {"Moscow", valueOf, valueOf2, valueOf3};
        Object[] objArr3 = {"London", Double.valueOf(51.5072d), Double.valueOf(-0.1276d), valueOf3};
        Object[] objArr4 = {"New York", Double.valueOf(40.7128d), Double.valueOf(-74.006d), valueOf3};
        Double valueOf4 = Double.valueOf(25.1972d);
        Double valueOf5 = Double.valueOf(55.2744d);
        Float valueOf6 = Float.valueOf(13.0f);
        r = new Object[][]{objArr, objArr2, objArr3, objArr4, new Object[]{"Dubai", valueOf4, valueOf5, valueOf6}, new Object[]{"Tokyo", Double.valueOf(35.6812d), Double.valueOf(139.7671d), valueOf6}, new Object[]{"Yerevan", Double.valueOf(40.1792d), Double.valueOf(44.4991d), Float.valueOf(14.0f)}, new Object[]{"Street level (Berlin)", Double.valueOf(52.5163d), Double.valueOf(13.3777d), Float.valueOf(17.0f)}};
    }

    public y08() {
        super(null);
        this.e = "opening release...";
        this.f = new w08(this, (byte) 0);
    }

    public final void Z() {
        String str;
        bs6 bs6Var = this.c;
        if (bs6Var != null && this.a != null) {
            try {
                boolean z = this.d;
                HashMap hashMap = (HashMap) bs6Var.e;
                if (!z) {
                    str = "style.json";
                } else {
                    str = "style-dark.json";
                }
                String str2 = (String) hashMap.get(str);
                if (str2 == null) {
                    str2 = (String) hashMap.get("style.json");
                }
                this.a.setRenderer(new j4c(this.c, new hs6(str2), bm.p));
            } catch (Exception e) {
                zf4.g(e, true);
                this.e = "style failed: " + e.getMessage();
            }
        }
    }

    public final void a0() {
        Utilities.e.b(new b08(this, fs6.d(this.currentAccount), (byte) 4));
    }

    public final void b0() {
        try {
            bm.g3(new b08(this, bs6.t(this.currentAccount), (byte) 3));
        } catch (Throwable th) {
            zf4.g(th, true);
            bm.g3(new x08(this, th, (byte) 0));
        }
    }

    public final void c0() {
        int size;
        String str;
        bm.r(this.f);
        if (this.a == null) {
            return;
        }
        fs6 d = fs6.d(this.currentAccount);
        e18 e18Var = this.a;
        Locale locale = Locale.US;
        String str2 = this.e;
        Float valueOf = Float.valueOf(e18Var.getZoom());
        Double valueOf2 = Double.valueOf(this.a.getCenterLat());
        Double valueOf3 = Double.valueOf(this.a.getCenterLon());
        synchronized (d) {
            size = d.e.size();
        }
        Integer valueOf4 = Integer.valueOf(size);
        Integer valueOf5 = Integer.valueOf(d.f());
        String renderStats = this.a.getRenderStats();
        if (this.d) {
            str = "night";
        } else {
            str = "day";
        }
        e18Var.setDebugText(String.format(locale, "%s%nz %.2f  %.5f, %.5f%npacks known %d, api calls %d%nrender %s%nstyle %s", str2, valueOf, valueOf2, valueOf3, valueOf4, valueOf5, renderStats, str));
        bm.h3(this.f, 1000L);
    }

    @Override
    public final View createView(Context context) {
        this.d = p0c.I.o();
        this.actionBar.setBackButtonImage(2131231248);
        this.actionBar.setTitle("Offline map");
        this.actionBar.setActionBarMenuOnItemClick(new bz5(this, (byte) 14));
        t7 a = this.actionBar.w().a(0, 2131231252);
        a.g(1, "Toggle day / night style");
        int i = 0;
        while (true) {
            Object[][] objArr = r;
            if (i < 8) {
                a.g(i + 10, "Go to " + objArr[i][0]);
                i++;
            } else {
                a.g(3, "Location preview benchmark");
                a.g(2, "Clear map cache");
                FrameLayout frameLayout = new FrameLayout(context);
                e18 e18Var = new e18(context);
                this.a = e18Var;
                e18Var.setListener(new rq6(this, (byte) 25));
                this.a.e(20.0d, 0.0d, 1.2f);
                frameLayout.addView(this.a, n6f.c(-1.0f, -1));
                ImageView imageView = new ImageView(context);
                this.b = imageView;
                imageView.setVisibility(8);
                this.b.setOnClickListener(new f20((byte) 10));
                frameLayout.addView(this.b, n6f.d(277, 195.0f, 81, 0.0f, 0.0f, 0.0f, 24.0f));
                this.fragmentView = frameLayout;
                Utilities.e.b(new w08(this, (byte) 1));
                bm.h3(this.f, 500L);
                return frameLayout;
            }
        }
    }

    @Override
    public final void onFragmentDestroy() {
        bm.r(this.f);
        e18 e18Var = this.a;
        if (e18Var != null) {
            e18Var.w.shutdownNow();
            synchronized (e18Var.h) {
                e18Var.h.evictAll();
            }
        }
        super.onFragmentDestroy();
    }
}
