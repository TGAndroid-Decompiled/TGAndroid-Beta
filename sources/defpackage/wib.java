package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.RelativeSizeSpan;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class wib extends bd5 implements a38 {
    public static DecimalFormat A0;
    public static DecimalFormat z0;
    public FrameLayout V;
    public k25 W;
    public vib X;
    public k3b Y;
    public u79 Z;
    public View a0;
    public bp0 b0;
    public bp0 c0;
    public bp0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public u79 k0;
    public hs4 l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public ip o0;
    public TextView p0;
    public z71 q0;
    public af6 r0;
    public z71 s0;
    public csd t0;
    public z71 u0;
    public z71 v0;
    public boolean w0;
    public boolean x0;
    public zb y0;
    public int e0 = -1;
    public final tcb j0 = new tcb(this, (byte) 6);

    public wib() {
        this.Q = true;
    }

    public static CharSequence B1(CharSequence charSequence, boolean z) {
        hr2[] hr2VarArr;
        sie c;
        if (z && (charSequence instanceof Spanned)) {
            for (hr2 hr2Var : (hr2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), hr2.class)) {
                Drawable drawable = hr2Var.c;
                if (drawable != null && !(drawable instanceof sie) && (c = sie.c(a.b.getResources(), 2131231972, null)) != null) {
                    c.setBounds(hr2Var.c.getBounds());
                    hr2Var.c = c;
                    hr2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public static void K0(wmd wmdVar, int i, TL_stars.StarGift starGift, krd krdVar) {
        CharSequence K;
        CharSequence concat;
        TextView textView = (TextView) ((tmd) wmdVar.g(qo6.M0(2131750180, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        zn6 zn6Var = new zn6(textView, an.M(90.0f), 0, krdVar);
        zn6Var.a(ord.q1(0.21f, textView.getPaint().getColor()), ord.q1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(zn6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (!starGift.sold_out) {
            final sgb v = sgb.v(i, false);
            final long j = starGift.id;
            final rx9 rx9Var = new rx9(textView, (byte) 16);
            final boolean[] zArr = {false};
            final a38[] a38VarArr = {new a38() {
                @Override
                public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                    int i4;
                    sgb sgbVar;
                    TL_stars.StarGift G;
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0] && i2 == (i4 = e38.L3) && (G = (sgbVar = sgb.this).G(j)) != null) {
                        zArr2[0] = true;
                        e38.f(sgbVar.a).n(a38VarArr[0], i4);
                        rx9Var.a(G);
                    }
                }
            }};
            int i2 = v.a;
            e38 f = e38.f(i2);
            a38 a38Var = a38VarArr[0];
            int i3 = e38.L3;
            f.a(a38Var, i3);
            TL_stars.StarGift G = v.G(j);
            if (G != null) {
                zArr[0] = true;
                e38.f(i2).n(a38VarArr[0], i3);
                rx9Var.a(G);
                return;
            }
            return;
        }
        boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
        int i4 = starGift.availability_remains;
        if (z) {
            if (i4 <= 0) {
                concat = qo6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
            } else {
                concat = qo6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(qo6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
            }
            textView.setText(concat);
            return;
        }
        int i5 = starGift.availability_total;
        if (i4 <= 0) {
            K = qo6.H(',', "Gift2Availability2ValueNone", i5);
        } else {
            K = qo6.K("Gift2Availability4Value", i4, ',', qo6.E(i5, ','));
        }
        textView.setText(K);
    }

    public static void L0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new aib(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
    }

    public static SpannableStringBuilder O0(TL_stars.StarsAmount starsAmount) {
        return P0(starsAmount, 0.777f, ',');
    }

    public static SpannableStringBuilder P0(TL_stars.StarsAmount starsAmount, float f, char c) {
        double d;
        int i;
        if (A0 == null) {
            A0 = new DecimalFormat("0.###", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String str = "";
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            long j = starsAmount.amount;
            if (j % 1000000000 != 0) {
                String format = A0.format(j / 1.0E9d);
                spannableStringBuilder.append((CharSequence) format);
                int indexOf = format.indexOf(".");
                if (indexOf >= 0) {
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(f), indexOf, spannableStringBuilder.length(), 33);
                    return spannableStringBuilder;
                }
            } else {
                if (starsAmount.negative()) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) str.concat(qo6.E(Math.abs(starsAmount.amount / 1000000000), c)));
                return spannableStringBuilder;
            }
        } else {
            long j2 = starsAmount.amount;
            int i2 = starsAmount.nanos;
            boolean z = false;
            if (i2 < 0 && j2 > 0) {
                i = -1;
                d = 1.0E9d;
            } else if (i2 > 0 && j2 < 0) {
                d = 1.0E9d;
                i = 1;
            } else {
                d = 1.0E9d;
                i = 0;
            }
            long j3 = i + j2;
            int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i3 != 0 ? i3 < 0 : i2 < 0) {
                z = true;
            }
            if (i2 != 0) {
                if (z) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) str.concat(qo6.E(Math.abs(j3), c)));
                DecimalFormat decimalFormat = A0;
                int i4 = starsAmount.nanos;
                double d2 = i4;
                if (i4 < 0) {
                    d2 += d;
                }
                String format2 = decimalFormat.format(d2 / d);
                int indexOf2 = format2.indexOf(".");
                if (indexOf2 >= 0) {
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) format2.substring(indexOf2));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(f), length + 1, spannableStringBuilder.length(), 33);
                }
            } else {
                if (z) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) str.concat(qo6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Q0(TL_stars.StarsAmount starsAmount, float f, char c) {
        double d;
        int i;
        boolean z;
        if (A0 == null) {
            A0 = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            String format = A0.format(starsAmount.amount / 1.0E9d);
            spannableStringBuilder.append((CharSequence) format);
            int indexOf = format.indexOf(".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(f), indexOf, spannableStringBuilder.length(), 33);
                return spannableStringBuilder;
            }
        } else {
            long j = starsAmount.amount;
            int i2 = starsAmount.nanos;
            if (i2 < 0 && j > 0) {
                i = -1;
                d = 1.0E9d;
            } else if (i2 > 0 && j < 0) {
                d = 1.0E9d;
                i = 1;
            } else {
                d = 1.0E9d;
                i = 0;
            }
            long j2 = i + j;
            int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i3 != 0 ? i3 < 0 : i2 < 0) {
                z = true;
            } else {
                z = false;
            }
            String str = "";
            if (Math.abs(j2) <= 1000 && starsAmount.nanos != 0) {
                if (z) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) str.concat(qo6.E(Math.abs(j2), c)));
                DecimalFormat decimalFormat = A0;
                int i4 = starsAmount.nanos;
                double d2 = i4;
                if (i4 < 0) {
                    d2 += d;
                }
                String format2 = decimalFormat.format(d2 / d);
                int indexOf2 = format2.indexOf(".");
                if (indexOf2 >= 0) {
                    int length = spannableStringBuilder.length();
                    String substring = format2.substring(indexOf2);
                    if (substring.length() > 1) {
                        spannableStringBuilder.append((CharSequence) substring.substring(0, Math.min(substring.length(), 3)));
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(f), length + 1, spannableStringBuilder.length(), 33);
                    }
                }
            } else if (starsAmount.amount <= 1000) {
                if (z) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) str.concat(qo6.E(Math.abs(j2), c)));
                return spannableStringBuilder;
            } else {
                if (z) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) (str + an.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder R0(TL_stars.StarsAmount starsAmount) {
        double d;
        int i;
        String str;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            DecimalFormat decimalFormat = A0;
            if (decimalFormat == null) {
                decimalFormat = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
                A0 = decimalFormat;
            }
            String format = decimalFormat.format(starsAmount.amount / 1.0E9d);
            spannableStringBuilder.append((CharSequence) format);
            int indexOf = format.indexOf(".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.777f), indexOf, spannableStringBuilder.length(), 33);
            }
            return spannableStringBuilder;
        }
        long j = starsAmount.amount;
        int i2 = starsAmount.nanos;
        boolean z = false;
        if (i2 < 0 && j > 0) {
            i = -1;
            d = 1.0E9d;
        } else if (i2 > 0 && j < 0) {
            d = 1.0E9d;
            i = 1;
        } else {
            d = 1.0E9d;
            i = 0;
        }
        long j2 = i + j;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 != 0 ? i3 < 0 : i2 < 0) {
            z = true;
        }
        if (i2 != 0) {
            if (z) {
                str = "-";
            } else {
                str = "";
            }
            spannableStringBuilder.append((CharSequence) str.concat(qo6.E(Math.abs(j2), ',')));
            DecimalFormat decimalFormat2 = A0;
            if (decimalFormat2 == null) {
                decimalFormat2 = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
                A0 = decimalFormat2;
            }
            int i4 = starsAmount.nanos;
            double d2 = i4;
            if (i4 < 0) {
                d2 += d;
            }
            String format2 = decimalFormat2.format(d2 / d);
            int indexOf2 = format2.indexOf(".");
            if (indexOf2 >= 0) {
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) format2.substring(indexOf2));
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.777f), length + 1, spannableStringBuilder.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) qo6.M0(2131744537, null));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) qo6.H(',', "Stars", (int) j));
        return spannableStringBuilder;
    }

    public static String S0(long j) {
        String str;
        DecimalFormat decimalFormat = z0;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("0.####", new DecimalFormatSymbols(Locale.US));
            z0 = decimalFormat;
        }
        if (j % 1000000000 != 0) {
            return decimalFormat.format(j / 1.0E9d);
        }
        if (j < 0) {
            str = "-";
        } else {
            str = "";
        }
        return str.concat(qo6.E(Math.abs(j / 1000000000), ','));
    }

    public static String T0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (starsTransaction.stargift_drop_original_details) {
            return qo6.M0(2131744385, null);
        }
        if (starsTransaction.posts_search) {
            return qo6.M0(2131744389, null);
        }
        if (starsTransaction.premium_gift) {
            return qo6.M0(2131744388, null);
        }
        if (starsTransaction.phonegroup_message) {
            if (starsTransaction.reaction) {
                i5 = 2131744397;
            } else {
                i5 = 2131744398;
            }
            return qo6.M0(i5, null);
        } else if (starsTransaction.paid_message) {
            return qo6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        } else {
            if (starsTransaction.floodskip) {
                return qo6.M0(2131744412, null);
            }
            if (!starsTransaction.extended_media.isEmpty()) {
                return qo6.M0(2131744657, null);
            }
            TL_stars.StarsAmount starsAmount = starsTransaction.amount;
            int i6 = starsTransaction.flags;
            if ((131072 & i6) == 0 && (65536 & i6) != 0) {
                return qo6.a0(null, null, 2131744614, fc.R0(starsTransaction.starref_commission_permille));
            }
            if (starsTransaction.stargift != null) {
                if (starsTransaction.stargift_prepaid_upgrade) {
                    return qo6.M0(2131749796, null);
                }
                boolean z2 = starsTransaction.refund;
                boolean z3 = starsTransaction.stargift_auction_bid;
                if (z2) {
                    if (z3) {
                        i4 = 2131749795;
                    } else if (starsAmount.amount > 0) {
                        if (starsTransaction.stargift_upgrade) {
                            i4 = 2131749792;
                        } else {
                            i4 = 2131749793;
                        }
                    } else {
                        i4 = 2131749794;
                    }
                    return qo6.M0(i4, null);
                }
                if (z3) {
                    i3 = 2131749798;
                } else if (starsAmount.amount > 0) {
                    i3 = 2131749797;
                } else if (starsTransaction.stargift_upgrade) {
                    i3 = 2131749789;
                } else {
                    i3 = 2131749790;
                }
                return qo6.M0(i3, null);
            }
            if (starsTransaction.subscription) {
                int i7 = starsTransaction.subscription_period;
                if (i7 == 2592000) {
                    return qo6.M0(2131744616, null);
                }
                if (i7 == 300) {
                    return "5-minute subscription fee";
                }
                if (i7 == 60) {
                    return "Minute subscription fee";
                }
            }
            if ((i6 & 8192) != 0) {
                return qo6.M0(2131744546, null);
            }
            if (starsTransaction.gift) {
                int i8 = 2131744555;
                if (starsTransaction.sent_by != null) {
                    if (zfe.D(kq7.w1(i).b2(Long.valueOf(dm3.n(starsTransaction.sent_by))))) {
                        i8 = 2131744554;
                    }
                    return qo6.M0(i8, null);
                }
                return qo6.M0(2131744555, null);
            }
            String str = starsTransaction.title;
            if (str != null) {
                return str;
            }
            long n = dm3.n(starsTransaction.peer.peer);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i9 != 0) {
                int i10 = mfe.w0;
                if (i9 >= 0) {
                    return zfe.r(kq7.w1(i10).b2(Long.valueOf(n)));
                }
                TLRPC.Chat O0 = kq7.w1(i10).O0(Long.valueOf(-n));
                if (O0 == null) {
                    return "";
                }
                return O0.title;
            }
            TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
            if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment) {
                if (!z) {
                    boolean z4 = starsTransaction.refund;
                    TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
                    if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                        i2 = 2131744404;
                        return qo6.M0(i2, null);
                    }
                }
                i2 = 2131744374;
                return qo6.M0(i2, null);
            } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                return qo6.M0(2131744414, null);
            } else {
                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                    return qo6.M0(2131744415, null);
                }
                return qo6.M0(2131744376, null);
            }
        }
    }

    public static SpannableStringBuilder Z0(CharSequence charSequence, float f) {
        return a1(charSequence, f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder a1(CharSequence charSequence, float f, float f2, float f3) {
        SpannableStringBuilder spannableStringBuilder;
        if (charSequence == null) {
            return null;
        }
        if (!(charSequence instanceof SpannableStringBuilder)) {
            spannableStringBuilder = new SpannableStringBuilder(charSequence);
        } else {
            spannableStringBuilder = (SpannableStringBuilder) charSequence;
        }
        SpannableString spannableString = new SpannableString("💎 ");
        hr2 hr2Var = new hr2(2131231060, 0);
        hr2Var.d = false;
        hr2Var.r = 0.0f;
        hr2Var.s = f2;
        hr2Var.K = f3;
        hr2Var.L = f;
        hr2Var.M = f;
        spannableString.setSpan(hr2Var, 0, spannableString.length() - 1, 33);
        an.N2(spannableStringBuilder, "💎", "💎️");
        an.N2(spannableStringBuilder, "💎", "💎 ");
        an.N2(spannableStringBuilder, spannableString, "💎");
        an.N2(spannableStringBuilder, "XTR", "XTR ");
        an.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder b1(CharSequence charSequence) {
        return c1(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder c1(CharSequence charSequence, float f, hr2[] hr2VarArr) {
        return g1(false, charSequence, f, hr2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder d1(CharSequence charSequence, boolean z) {
        return f1(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder e1(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return f1(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder f1(boolean z, CharSequence charSequence, float f, hr2[] hr2VarArr) {
        return g1(z, charSequence, f, hr2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder g1(boolean z, CharSequence charSequence, float f, hr2[] hr2VarArr, float f2, float f3, float f4) {
        SpannableStringBuilder spannableStringBuilder;
        String str;
        hr2 hr2Var;
        int i;
        if (charSequence == null) {
            return null;
        }
        if (!(charSequence instanceof SpannableStringBuilder)) {
            spannableStringBuilder = new SpannableStringBuilder(charSequence);
        } else {
            spannableStringBuilder = (SpannableStringBuilder) charSequence;
        }
        if (!z) {
            str = "⭐";
        } else {
            str = "TON";
        }
        SpannableString spannableString = new SpannableString(str.concat(" "));
        if (hr2VarArr == null || (hr2Var = hr2VarArr[0]) == null) {
            if (z) {
                i = 2131231971;
            } else {
                i = 2131232322;
            }
            hr2Var = new hr2(i, 0);
            if (hr2VarArr != null) {
                hr2VarArr[0] = hr2Var;
            }
        }
        hr2Var.r = f2;
        hr2Var.s = f3;
        hr2Var.K = f4;
        if (z) {
            hr2Var.d = false;
            float f5 = f * 0.2f;
            hr2Var.L = f5;
            hr2Var.M = f5;
        } else {
            hr2Var.L = f;
            hr2Var.M = f;
        }
        spannableString.setSpan(hr2Var, 0, spannableString.length() - 1, 33);
        an.N2(spannableStringBuilder, "⭐", "⭐️");
        an.N2(spannableStringBuilder, "⭐", "⭐ ");
        an.N2(spannableStringBuilder, spannableString, "⭐");
        an.N2(spannableStringBuilder, "XTR", "XTR ");
        an.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder h1(boolean z, String str, hr2[] hr2VarArr) {
        hr2 hr2Var;
        int i;
        float f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (hr2VarArr == null || (hr2Var = hr2VarArr[0]) == null) {
            if (z) {
                i = 2131231971;
            } else {
                i = 2131232322;
            }
            hr2Var = new hr2(i, 0);
            if (z) {
                f = 0.222f;
            } else {
                f = 1.13f;
            }
            hr2Var.L = f;
            hr2Var.M = f;
        }
        if (z) {
            hr2Var.d = false;
        }
        if (hr2VarArr != null) {
            hr2VarArr[0] = hr2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(hr2Var, 0, spannableString.length() - 1, 33);
        an.N2(spannableStringBuilder, "⭐", "⭐️");
        an.N2(spannableStringBuilder, "⭐", "⭐ ");
        an.N2(spannableStringBuilder, spannableString, "⭐");
        an.N2(spannableStringBuilder, "XTR", "XTR ");
        an.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder i1(TL_stars.StarsAmount starsAmount, String str, hr2[] hr2VarArr) {
        return j1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, hr2VarArr);
    }

    public static android.text.SpannableStringBuilder j1(boolean r5, java.lang.CharSequence r6, float r7, defpackage.hr2[] r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wib.j1(boolean, java.lang.CharSequence, float, hr2[]):android.text.SpannableStringBuilder");
    }

    public static ohb k1(vg0 vg0Var, ImageReceiver imageReceiver, String str, boolean z) {
        int i;
        int i2 = imageReceiver.d;
        final mq3 mq3Var = new mq3(z, i2, str, imageReceiver, new boolean[1]);
        mq3Var.run();
        e38 f = e38.f(i2);
        if (z) {
            i = e38.a3;
        } else {
            i = e38.Z2;
        }
        return new ohb(f.h(vg0Var, i, new qhe() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                mq3 mq3Var2 = mq3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        mq3Var2.run();
                        return;
                    default:
                        mq3Var2.run();
                        return;
                }
            }
        }), e38.f(i2).h(vg0Var, e38.A0, new qhe() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                mq3 mq3Var2 = mq3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        mq3Var2.run();
                        return;
                    default:
                        mq3Var2.run();
                        return;
                }
            }
        }), (byte) 0);
    }

    public static void l1(vg0 vg0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 1000) {
            str = "2⃣";
        } else if (j < 2500) {
            str = "3⃣";
        } else {
            str = "4⃣";
        }
        k1(vg0Var, imageReceiver, str, false);
    }

    public static void m1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize y = hk4.y(document.thumbs, i, false, null, false);
        imageReceiver.Y(oz5.b(document), kl4.o(i, i, "_"), oz5.c(y, document), kl4.o(i, i, "_"), bw3.d(document.thumbs, ord.U6, 0.35f, false), 0L, null, null, 0);
    }

    public static void n1(ImageReceiver imageReceiver, TL_stars.StarGift starGift, int i) {
        TLRPC.Document document;
        if (starGift == null) {
            document = null;
        } else {
            document = starGift.getDocument();
        }
        m1(imageReceiver, document, i);
    }

    public static ohb o1(vg0 vg0Var, ImageReceiver imageReceiver, int i) {
        String str;
        if (i != 3) {
            if (i != 6) {
                if (i != 12) {
                    if (i != 24) {
                        str = "1⃣";
                    } else {
                        str = "5⃣";
                    }
                } else {
                    str = "4⃣";
                }
            } else {
                str = "3⃣";
            }
        } else {
            str = "2⃣";
        }
        return k1(vg0Var, imageReceiver, str, false);
    }

    public static void p1(vg0 vg0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 10000000000L) {
            str = "2⃣";
        } else if (j <= 50000000000L) {
            str = "1⃣";
        } else {
            str = "3⃣";
        }
        k1(vg0Var, imageReceiver, str, true);
    }

    public static void q1(Context context, int i, long j, TL_stories.Boost boost, krd krdVar) {
        int i2;
        if (context == null) {
            return;
        }
        d01 h = de9.h(1, krdVar, context, false);
        LinearLayout j2 = de9.j(context, 1);
        j2.setPadding(0, an.M(20.0f), 0, an.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, tzg.t(-1, 150, 7, 0, 0, 0, 10));
        cib cibVar = new cib(context, 70, 0);
        frameLayout.addView(cibVar, tzg.c(-1.0f, -1));
        k25 k25Var = new k25(context, 1, 2);
        a25 a25Var = k25Var.b;
        a25Var.z = ord.Ok;
        a25Var.A = ord.Pk;
        a25Var.b();
        k25Var.setStarParticlesView(cibVar);
        frameLayout.addView(k25Var, tzg.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        k25Var.setPaused(false);
        TextView textView = new TextView(context);
        kl4.w(textView, ord.d5, krdVar, 1, 20.0f);
        textView.setGravity(17);
        d01[] d01VarArr = new d01[1];
        textView.setText(qo6.H(' ', "BoostStars", (int) boost.stars));
        TextView l = de9.l(j2, textView, tzg.t(-1, -2, 17, 20, 0, 20, 4), context);
        l.setBackground(ord.Z(an.M(20.0f), -6915073));
        l.setTextColor(-1);
        l.setTextSize(1, 11.33f);
        l.setPadding(an.M(4.0f), 0, an.M(8.33f), 0);
        l.setGravity(17);
        l.setTypeface(an.o());
        int i3 = boost.multiplier;
        if (i3 == 0) {
            i3 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(qo6.H(' ', "BoostingBoostsCount", i3)));
        hr2 hr2Var = new hr2(2131231941, 2);
        hr2Var.r = 0.0f;
        hr2Var.s = an.M(0.66f);
        spannableStringBuilder.setSpan(hr2Var, 0, 1, 33);
        l.setText(spannableStringBuilder);
        j2.addView(l, tzg.t(-2, 20, 17, 20, 4, 20, 4));
        wmd wmdVar = new wmd(context, krdVar);
        wmdVar.o(qo6.M0(2131753582, null), i, j, new ahb(d01VarArr, j, (byte) 6));
        wmdVar.g(qo6.M0(2131753581, null), qo6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = qo6.M0(2131753570, null);
            String M02 = qo6.M0(2131753569, null);
            i2 = 1;
            nya nyaVar = new nya(d01VarArr, j, boost, (byte) 3);
            d01VarArr = d01VarArr;
            wmdVar.j(M0, M02, nyaVar);
        } else {
            i2 = 1;
        }
        String M03 = qo6.M0(2131753617, null);
        String format = qo6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = qo6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        wmdVar.g(M03, qo6.a0(null, null, 2131742129, objArr), null, null);
        String M04 = qo6.M0(2131753562, null);
        String format3 = qo6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = qo6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        wmdVar.g(M04, qo6.a0(null, null, 2131742129, objArr2), null, null);
        j2.addView(wmdVar, tzg.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        pj6 pj6Var = new pj6(context, krdVar);
        qsd.X(pj6Var, ord.t6, krdVar);
        qsd.G(pj6Var, ord.Rc, krdVar);
        pj6Var.setTextSize(i2, 14.0f);
        pj6Var.setText(an.S2(qo6.M0(2131744379, null), -1, 0, new cj1(context, (byte) 17), null));
        pj6Var.setGravity(17);
        j2.addView(pj6Var, tzg.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        z71 z71Var = new z71(krdVar, context, true);
        z71Var.i(qo6.M0(2131747396, null), false, true);
        z71Var.setOnClickListener(new g5(d01VarArr, (byte) 5));
        j2.addView(z71Var, tzg.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.Q = j2;
        d01VarArr[0] = h;
        h.U0 = false;
        h.D();
        e T = LaunchActivity.T();
        if (!an.S1() && !an.w1(T)) {
            d01VarArr[0].U(T);
        }
        k25Var.setPaused(false);
        d01VarArr[0].show();
        d01VarArr[0].m(new tcb(k25Var, (byte) 7));
    }

    public static mma r1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, jhe jheVar, krd krdVar) {
        hl resellAmount;
        il ilVar = il.a;
        if (tL_starGiftUnique == null) {
            resellAmount = hl.h(kq7.w1(i).r4.o.f(), ilVar);
        } else if (tL_starGiftUnique.resale_ton_only) {
            resellAmount = tL_starGiftUnique.getResellAmount(il.b);
        } else {
            resellAmount = tL_starGiftUnique.getResellAmount(ilVar);
        }
        mma mmaVar = new mma(context, krdVar, i, resellAmount, new pu9(jheVar, r8, (byte) 21));
        mma[] mmaVarArr = {mmaVar};
        mmaVar.show();
        return mmaVarArr[0];
    }

    public static void s1(Context context, long j, boolean z, final jhe jheVar, krd krdVar) {
        int i;
        int i2;
        CharSequence l;
        d01[] d01VarArr;
        long j2;
        boolean z2 = false;
        d01 h = de9.h(1, krdVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(an.o());
        z71 z71Var = null;
        textView.setText(qo6.M0(2131747297, null));
        textView.setTextSize(1, 20.0f);
        int i3 = ord.A6;
        qsd.X(textView, i3, krdVar);
        linearLayout.addView(textView, tzg.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        wa8 wa8Var = new wa8(context, krdVar);
        wa8Var.setForceForceUseCenter(true);
        wa8Var.setText(qo6.M0(2131747298, null));
        wa8Var.setLeftPadding(an.M(36.0f));
        qsd.X(editTextBoldCursor, i3, krdVar);
        editTextBoldCursor.setCursorSize(an.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = an.M(16.0f);
        editTextBoldCursor.setPadding(an.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        qsd.C(editTextBoldCursor, ord.fg, krdVar);
        qsd.l(editTextBoldCursor, 36, ord.gg, krdVar);
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor.setGravity(i);
        editTextBoldCursor.setOnFocusChangeListener(new iw0(wa8Var, editTextBoldCursor, (byte) 2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232791);
        linearLayout2.addView(imageView, tzg.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, tzg.p(-1, -2, 1.0f, 119));
        wa8Var.e(editTextBoldCursor);
        wa8Var.addView(linearLayout2, tzg.e(-1, -2, 48));
        linearLayout.addView(wa8Var, tzg.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        qsd.X(textView2, ord.u6, null);
        wa8Var.addView(textView2, tzg.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        pj6 pj6Var = new pj6(context, null);
        pj6Var.setText(an.I2(an.S2(qo6.M0(2131747300, null), -1, 0, new cj1(context, (byte) 18), null), true));
        pj6Var.setTextSize(1, 12.0f);
        qsd.X(pj6Var, ord.t6, krdVar);
        qsd.G(pj6Var, ord.Rc, krdVar);
        linearLayout.addView(pj6Var, tzg.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final z71 g = ayb.g(24, krdVar, context, true);
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i4 > 0) {
            i2 = 2131747296;
        } else {
            i2 = 2131747302;
        }
        g.i(qo6.M0(i2, null), false, true);
        linearLayout.addView(g, tzg.o(-1, 48));
        if (i4 > 0 && z) {
            z71 g2 = ayb.g(24, krdVar, context, false);
            g2.i(qo6.M0(2131747301, null), false, false);
            linearLayout.addView(g2, tzg.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            z71Var = g2;
        }
        h.Q = linearLayout;
        final d01[] d01VarArr2 = {h};
        if (i4 <= 0) {
            l = "";
        } else {
            l = Long.toString(j);
        }
        editTextBoldCursor.setText(l);
        editTextBoldCursor.addTextChangedListener(new bib(editTextBoldCursor, wa8Var, j, z, g, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                if (i5 != 5) {
                    return false;
                }
                boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return true;
                }
                zArr2[0] = true;
                g.setLoading(true);
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                jheVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new jhb(editTextBoldCursor2, d01VarArr2, (byte) 1));
                return true;
            }
        });
        hhb hhbVar = new hhb(zArr, jheVar, editTextBoldCursor, g, d01VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        g.setOnClickListener(hhbVar);
        if (z71Var != null) {
            z71 z71Var2 = z71Var;
            hhb hhbVar2 = new hhb(zArr, jheVar, z71Var2, editTextBoldCursor2, d01VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            d01VarArr = d01VarArr2;
            z71Var2.setOnClickListener(hhbVar2);
        } else {
            d01VarArr = d01VarArr2;
        }
        d01VarArr[0].D();
        d01VarArr[0].setOnDismissListener(new sm4(editTextBoldCursor2, (byte) 3));
        d01VarArr[0].show();
        e R = LaunchActivity.R();
        if (R instanceof rx1) {
            z2 = ((rx1) R).pa();
        }
        jhb jhbVar = new jhb(d01VarArr, editTextBoldCursor2);
        if (z2) {
            j2 = 200;
        } else {
            j2 = 80;
        }
        an.i3(jhbVar, j2);
    }

    public static defpackage.d01 t1(final android.content.Context r61, final boolean r62, final long r63, final int r65, final org.telegram.tgnet.tl.TL_stars.StarsTransaction r66, final defpackage.krd r67) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wib.t1(android.content.Context, boolean, long, int, org.telegram.tgnet.tl.TL_stars$StarsTransaction, krd):d01");
    }

    public static void u1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, krd krdVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = null;
        starsTransaction.description = null;
        starsTransaction.photo = null;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = tL_messageActionPaymentRefunded.peer;
        starsTransaction.date = i2;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(tL_messageActionPaymentRefunded.total_amount);
        starsTransaction.id = tL_messageActionPaymentRefunded.charge.id;
        starsTransaction.refund = true;
        t1(activity, false, 0L, i, starsTransaction, krdVar);
    }

    public static void v1(Context context, int i, foc focVar, krd krdVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = focVar.title;
        starsTransaction.description = focVar.description;
        starsTransaction.photo = focVar.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = kq7.w1(i).C1(focVar.bot_id);
        starsTransaction.date = focVar.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-focVar.total_amount);
        starsTransaction.id = focVar.transaction_id;
        t1(context, false, 0L, i, starsTransaction, krdVar);
    }

    @Override
    public final void A0(boolean z) {
        bp0 bp0Var = this.d0;
        if (bp0Var != null && bp0Var.f != z) {
            bp0Var.a(z, true);
        }
    }

    public final void A1() {
        float f;
        View view = this.a0;
        if (view == null) {
            return;
        }
        bp0 bp0Var = this.b0;
        float f2 = 0.0f;
        if (bp0Var == null) {
            f = 0.0f;
        } else {
            f = bp0Var.e;
        }
        bp0 bp0Var2 = this.c0;
        if (bp0Var2 != null) {
            f2 = bp0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * an.M(44.0f)));
    }

    @Override
    public final void C0() {
        boolean z;
        w1("SAVE_BEFORE");
        super.C0();
        k3b k3bVar = this.Y;
        if (k3bVar != null && k3bVar.i0) {
            z = true;
        } else {
            z = false;
        }
        this.i0 = z;
        oo9 oo9Var = this.c;
        if (oo9Var != null && this.T >= 0) {
            this.U -= oo9Var.getPaddingTop();
        }
        w1("SAVE_AFTER");
    }

    public final void M0() {
        z1();
        oo9 oo9Var = this.c;
        if (oo9Var != null && this.Y != null && oo9Var.getLayoutParams() != null) {
            int z = w50.z(48.0f, this.f0, -an.M(8.0f));
            int z2 = w50.z(48.0f, this.g0, -an.M(8.0f));
            an.A3(this.c, 0, z, 0, z2);
            oo9 oo9Var2 = this.c;
            int i = -z;
            oo9Var2.setPadding(oo9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
            this.Y.A(i, -z2);
        }
    }

    public final void N0(ArrayList arrayList, wde wdeVar) {
        boolean z;
        oo9 oo9Var;
        int i;
        w1("FILL_BEFORE");
        k3b k3bVar = this.Y;
        if (k3bVar != null && k3bVar.i0) {
            z = true;
        } else {
            z = false;
        }
        this.e0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        sgb v = sgb.v(this.currentAccount, false);
        lce lceVar = new lce(-2);
        lceVar.c = (wb) super.w0(getParentActivity());
        arrayList.add(lceVar);
        arrayList.add(lce.k(this.m0));
        z71 z71Var = this.v0;
        if (z71Var != null) {
            if (getMessagesController().r4.N2.f) {
                i = 0;
            } else {
                i = 8;
            }
            z71Var.setVisibility(i);
        }
        arrayList.add(lce.E(null));
        if (getMessagesController().r4.T2.f) {
            arrayList.add(bc.i(-4, getThemedColor(ord.dk), cd2.j0(qo6.M0(2131743215, null)), qo6.M0(2131743216, null)));
            arrayList.add(lce.E(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(lce.v(qo6.M0(2131744656, null)));
            for (int i2 = 0; i2 < v.v.size(); i2++) {
                int i3 = nib.b;
                lce M = lce.M(nib.class);
                M.H = (TL_stars.StarsSubscription) v.v.get(i2);
                arrayList.add(M);
            }
            if (v.x) {
                arrayList.add(lce.q(arrayList.size(), 33));
            } else if (!v.y) {
                lce c = lce.c(-3, 2131230875, qo6.M0(2131744655, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(lce.E(null));
        }
        boolean K = v.K(0);
        this.w0 = K;
        if (K) {
            this.e0 = arrayList.size();
            arrayList.add(lce.n(this.Z, -2));
            if (z && (oo9Var = this.c) != null) {
                oo9Var.removeCallbacks(this.j0);
                this.c.post(this.j0);
            }
        } else {
            arrayList.add(lce.m(this.k0));
        }
        w1("FILL_AFTER");
    }

    public final void U0(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wib.U0(int):void");
    }

    public final void V0(Context context) {
        if (kq7.w1(this.currentAccount).B2()) {
            i5.b(this.currentAccount);
        } else {
            new mib(context, this.resourceProvider).show();
        }
    }

    public final void W0(Context context) {
        new mib(context, this.resourceProvider).show();
    }

    public final void X0() {
        sgb.v(this.currentAccount, false).r();
        b85.c1(true, hm0.a(this.currentAccount).b());
    }

    public final void Y0(lce lceVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                x51.b0(this).I(2131624238, qo6.M0(2131744612, null), an.X2(qo6.G((int) lceVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.l0.c(true);
                sgb.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                x51.b0(this).Q(2131624012, 36, qo6.a0(null, null, 2131743327, str)).j();
            }
        }
    }

    @Override
    public final View createView(final Context context) {
        boolean z;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i;
        this.K = false;
        this.I = an.M(238.0f);
        k3b k3bVar = new k3b(context);
        this.Y = k3bVar;
        boolean z2 = true;
        k3bVar.setDebugLoggingEnabled(true);
        this.Y.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            yw5 yw5Var = this.parentLayout;
            if (yw5Var != null && ((ActionBarLayout) yw5Var).W0) {
                i = 0;
            } else {
                i = an.m;
            }
            this.f0 = i;
            this.g0 = an.n;
        }
        this.Y.setGeometry(new g9a(this, (byte) 8));
        this.Y.A(-w50.z(48.0f, this.f0, -an.M(8.0f)), -w50.z(48.0f, this.g0, -an.M(8.0f)));
        k3b k3bVar2 = this.Y;
        k3bVar2.getClass();
        this.Z = new u79((byte) 9, context, k3bVar2);
        this.X = new vib(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.Y);
        this.k0 = new u79((byte) 10, context, this);
        super.createView(context);
        ad5 ad5Var = this.s;
        getBaseSimpleGlass().j(ad5Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new vi0(this, new shb(ad5Var, (byte) 0), (byte) 9);
        FrameLayout frameLayout = this.X.d;
        View view = new View(getParentActivity());
        this.a0 = view;
        view.setAlpha(0.0f);
        k3b k3bVar3 = this.Y;
        k3bVar3.addView(this.a0, k3bVar3.indexOfChild(frameLayout), tzg.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        wgb wgbVar = new wgb(this, (byte) 0);
        d93 d93Var = d93.h;
        bp0 bp0Var = new bp0(0, wgbVar, d93Var, 380L, false);
        this.b0 = bp0Var;
        this.c0 = new bp0(1, new wgb(this, (byte) 1), d93Var, 380L, false);
        this.d0 = new bp0(2, new wgb(this, (byte) 2), d93Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.M()) {
            z = false;
        } else {
            z = true;
        }
        bp0Var.a(z, false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new ncb(this, (byte) 1));
        z1();
        eo0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(r1g.m(this.resourceProvider));
        c.r(an.M(9.66f));
        c.s(an.M(18.0f));
        frameLayout.setBackground(c);
        yw5 yw5Var2 = this.parentLayout;
        if (yw5Var2 != null && ((ActionBarLayout) yw5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.V = frameLayout2;
        frameLayout2.setClickable(true);
        k25 k25Var = new k25(context, 1, 2);
        this.W = k25Var;
        a25 a25Var = k25Var.b;
        a25Var.z = ord.Ok;
        a25Var.A = ord.Pk;
        a25Var.b();
        this.W.setStarParticlesView(this.e);
        this.V.addView(this.W, tzg.d(190, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        r0(qo6.M0(2131743664, null), an.I2(an.S2(qo6.M0(2131743661, null), -1, 0, new cj1(context, (byte) 15), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93Var);
        lh3Var.n(350L);
        this.c.setItemAnimator(lh3Var);
        this.c.setOnItemClickListener(new ig9(this, (byte) 13));
        hs4 hs4Var = new hs4(getParentActivity());
        this.l0 = hs4Var;
        this.s.addView(hs4Var, tzg.c(-1.0f, -1));
        sgb v = sgb.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, an.M(24.0f), 0, an.M(10.0f));
        ip ipVar = new ip(getParentActivity(), false, true, false);
        this.o0 = ipVar;
        ipVar.setTypeface(an.o());
        this.o0.setTextSize(an.M(32.0f));
        this.o0.setGravity(17);
        qsd.U(this.o0, ord.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        wz5 wz5Var = new wz5(42.0f, this.currentAccount, this.o0);
        qj9 qj9Var = new qj9(2131624229, an.M(42.0f), an.M(42.0f));
        ImageReceiver imageReceiver = wz5Var.b;
        imageReceiver.f0(qj9Var);
        imageReceiver.L(2);
        wz5Var.f = false;
        wz5Var.h = -an.M(3.0f);
        this.n0.setSpan(wz5Var, 0, 1, 33);
        this.m0.addView(this.o0, tzg.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.p0 = textView;
        textView.setTextSize(1, 14.0f);
        this.p0.setGravity(17);
        this.p0.setText(qo6.M0(2131742136, null));
        qsd.X(this.p0, ord.t6, this.resourceProvider);
        this.m0.addView(this.p0, tzg.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout3 = new FrameLayout(getParentActivity());
        af6 af6Var = new af6((byte) 27, getParentActivity(), this);
        this.r0 = af6Var;
        frameLayout3.addView(af6Var);
        z71 z71Var = new z71(this.resourceProvider, getParentActivity(), true);
        this.s0 = z71Var;
        z71Var.f();
        this.s0.i("", false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) {
            public final wib b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                wib wibVar = this.b;
                switch (b) {
                    case 0:
                        wibVar.V0(context2);
                        return;
                    default:
                        wibVar.W0(context2);
                        return;
                }
            }
        });
        this.r0.addView(this.s0, tzg.e(-1, 48, 119));
        csd csdVar = new csd((byte) 19, getParentActivity(), this);
        this.t0 = csdVar;
        frameLayout3.addView(csdVar);
        z71 z71Var2 = new z71(this.resourceProvider, getParentActivity(), true);
        this.u0 = z71Var2;
        z71Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new hr2(2131231991, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) qo6.M0(2131744418, null));
        this.u0.i(spannableStringBuilder, false, true);
        this.u0.setOnClickListener(new View.OnClickListener(this) {
            public final wib b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                wib wibVar = this.b;
                switch (b) {
                    case 0:
                        wibVar.V0(context2);
                        return;
                    default:
                        wibVar.W0(context2);
                        return;
                }
            }
        });
        this.t0.addView(this.u0, tzg.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        z71 z71Var3 = new z71(this.resourceProvider, getParentActivity(), true);
        this.q0 = z71Var3;
        z71Var3.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new hr2(2131231987, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) qo6.M0(2131744475, null));
        this.q0.i(spannableStringBuilder2, false, true);
        this.q0.setOnClickListener(new View.OnClickListener(this) {
            public final wib b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                wib wibVar = this.b;
                switch (b) {
                    case 0:
                        wibVar.presentFragment(new rv0(0, wibVar.getUserConfig().e()));
                        return;
                    default:
                        wibVar.X0();
                        return;
                }
            }
        });
        this.t0.addView(this.q0, tzg.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.m0.addView(frameLayout3, tzg.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        z71 z71Var4 = new z71(this.resourceProvider, getParentActivity(), false);
        this.v0 = z71Var4;
        z71Var4.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new hr2(2131231904, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) qo6.M0(2131743662, null));
        this.v0.i(spannableStringBuilder3, false, true);
        this.v0.setOnClickListener(new View.OnClickListener(this) {
            public final wib b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                wib wibVar = this.b;
                switch (b) {
                    case 0:
                        wibVar.presentFragment(new rv0(0, wibVar.getUserConfig().e()));
                        return;
                    default:
                        wibVar.X0();
                        return;
                }
            }
        });
        this.m0.addView(this.v0, tzg.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        x1();
        zb zbVar = this.y0;
        if (zbVar != null) {
            zbVar.O(false);
        }
        bw0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = bw0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (v.m().amount <= 0 || h == null || (tL_starsRevenueStatus = h.status) == null || !tL_starsRevenueStatus.overall_revenue.positive()) {
            z2 = false;
        }
        y1(z2, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.B3;
        int i4 = e38.G3;
        int i5 = e38.F3;
        if (i == i5 || i == i4 || i == i3) {
            w1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            C0();
            zb zbVar = this.y0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            p0();
        } else if (i == i5) {
            sgb v = sgb.v(this.currentAccount, false);
            if (this.w0 != v.K(0)) {
                this.w0 = v.K(0);
                C0();
                zb zbVar2 = this.y0;
                if (zbVar2 != null) {
                    zbVar2.O(false);
                }
                p0();
            }
        } else if (i == i4) {
            zb zbVar3 = this.y0;
            if (zbVar3 != null) {
                zbVar3.O(true);
            }
        } else if (i == e38.E3) {
            x1();
        } else if (i == e38.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            x1();
        }
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        k3b k3bVar = this.Y;
        if (k3bVar == null || motionEvent == null || k3bVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.b.b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        e38.f(this.currentAccount).b(this, e38.B3);
        e38.f(this.currentAccount).b(this, e38.E3);
        e38.f(this.currentAccount).b(this, e38.F3);
        e38.f(this.currentAccount).b(this, e38.G3);
        e38.f(this.currentAccount).b(this, e38.I3);
        sgb.v(this.currentAccount, false).Q(true);
        sgb.v(this.currentAccount, false).P();
        sgb.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        oo9 oo9Var = this.c;
        if (oo9Var != null) {
            oo9Var.removeCallbacks(this.j0);
        }
        super.onFragmentDestroy();
        e38.f(this.currentAccount).n(this, e38.B3);
        e38.f(this.currentAccount).n(this, e38.E3);
        e38.f(this.currentAccount).n(this, e38.F3);
        e38.f(this.currentAccount).n(this, e38.G3);
        e38.f(this.currentAccount).n(this, e38.I3);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h0 = true;
        this.f0 = i2;
        this.g0 = i4;
        M0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        k25 k25Var = this.W;
        if (k25Var != null) {
            k25Var.setPaused(true);
            this.W.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        k25 k25Var = this.W;
        if (k25Var != null) {
            k25Var.setPaused(false);
            this.W.setDialogVisible(false);
        }
    }

    @Override
    public final void p0() {
        k3b k3bVar;
        w1("RESTORE_BEFORE");
        super.p0();
        if (this.i0 && (k3bVar = this.Y) != null && this.e0 != -1) {
            k3bVar.a();
        }
        this.i0 = false;
        w1("RESTORE_AFTER");
    }

    @Override
    public final void q0() {
        this.s.addView(this.Y, tzg.c(-1.0f, -1));
        this.Y.v(this.c, new wgb(this, (byte) 3));
        k3b k3bVar = this.Y;
        vib vibVar = this.X;
        k3bVar.y(vibVar, vibVar.b, new oga((byte) 22));
        this.Y.z(this.X.d);
        this.X.d.setLayoutParams(tzg.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        M0();
    }

    @Override
    public final to9 s0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new hz8(this, (byte) 26), getResourceProvider(), (byte) 4);
        this.y0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override
    public final xh6 t0(Context context) {
        k3b k3bVar = this.Y;
        k3bVar.getClass();
        return new uj2((Object) k3bVar, (byte) 5);
    }

    @Override
    public final neb u0() {
        return new cib(getParentActivity(), 75, 1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final View w0(Context context) {
        throw null;
    }

    public final void w1(String str) {
        boolean z;
        int top;
        if (this.Y != null) {
            StringBuilder p = g19.p("Stars event=", str, " row=");
            p.append(this.e0);
            p.append(" hasTransactions=");
            p.append(this.w0);
            p.append(" savedPosition=");
            p.append(this.T);
            p.append(" savedOffset=");
            p.append(this.U);
            p.append(" savedPinned=");
            p.append(this.i0);
            p.append(" boundaryAttached=");
            u79 u79Var = this.Z;
            int i = 0;
            if (u79Var != null && u79Var.getParent() != null) {
                z = true;
            } else {
                z = false;
            }
            p.append(z);
            p.append(" boundaryTop=");
            u79 u79Var2 = this.Z;
            if (u79Var2 == null) {
                top = 0;
            } else {
                top = u79Var2.getTop();
            }
            p.append(top);
            p.append(" boundaryHeight=");
            u79 u79Var3 = this.Z;
            if (u79Var3 != null) {
                i = u79Var3.getHeight();
            }
            p.append(i);
            Log.d("SiblingScroll", p.toString());
            k3b k3bVar = this.Y;
            if (!k3bVar.a) {
                return;
            }
            k3bVar.b = Math.max(k3bVar.b, 30);
            k3bVar.f(str, null, 0, 0, true);
        }
    }

    public final void x1() {
        int i;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        sgb v = sgb.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) P0(v.m(), 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        z71 z71Var = this.s0;
        if (v.m().amount > 0) {
            i = 2131744603;
        } else {
            i = 2131744604;
        }
        z71Var.i(qo6.M0(i, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = bw0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        y1(z, true);
    }

    @Override
    public final float y0() {
        oo9 oo9Var = this.c;
        if (oo9Var == null) {
            return 0.0f;
        }
        return oo9Var.getY();
    }

    public final void y1(final boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        this.x0 = z;
        af6 af6Var = this.r0;
        float f3 = 1.0f;
        int i2 = 0;
        if (z2) {
            af6Var.setVisibility(0);
            this.t0.setVisibility(0);
            ViewPropertyAnimator animate = this.r0.animate();
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            animate.alpha(f2).withEndAction(new Runnable(this) {
                public final wib b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    wib wibVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                wibVar.r0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                wibVar.t0.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            ViewPropertyAnimator animate2 = this.t0.animate();
            if (!z) {
                f3 = 0.0f;
            }
            animate2.alpha(f3).withEndAction(new Runnable(this) {
                public final wib b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    wib wibVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                wibVar.r0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                wibVar.t0.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            return;
        }
        af6Var.animate().cancel();
        this.t0.animate().cancel();
        csd csdVar = this.t0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        csdVar.setAlpha(f);
        af6 af6Var2 = this.r0;
        if (z) {
            f3 = 0.0f;
        }
        af6Var2.setAlpha(f3);
        csd csdVar2 = this.t0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        csdVar2.setVisibility(i);
        af6 af6Var3 = this.r0;
        if (z) {
            i2 = 8;
        }
        af6Var3.setVisibility(i2);
    }

    @Override
    public final View z0() {
        return this.Y;
    }

    public final void z1() {
        if (this.a0 == null) {
            return;
        }
        int M = an.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.f0;
        ViewGroup.LayoutParams layoutParams = this.a0.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.a0.setLayoutParams(layoutParams);
        }
        A1();
    }
}
