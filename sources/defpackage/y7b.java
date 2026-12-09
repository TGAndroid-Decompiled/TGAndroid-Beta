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
public final class y7b extends p65 implements zu7 {
    public static DecimalFormat w0;
    public static DecimalFormat x0;
    public FrameLayout S;
    public tw4 T;
    public x7b U;
    public cta V;
    public uy8 W;
    public View X;
    public nn0 Y;
    public nn0 Z;
    public nn0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public uy8 h0;
    public bn4 i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public io l0;
    public TextView m0;
    public l61 n0;
    public i46 o0;
    public l61 p0;
    public bxb q0;
    public l61 r0;
    public l61 s0;
    public boolean t0;
    public boolean u0;
    public zb v0;
    public int b0 = -1;
    public final jea g0 = new jea(this, (byte) 26);

    public y7b() {
        this.N = true;
    }

    public static void C0(urb urbVar, int i, TL_stars.StarGift starGift, iwb iwbVar) {
        CharSequence K;
        CharSequence concat;
        TextView textView = (TextView) ((rrb) urbVar.g(kh6.M0(2131750254, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        tg6 tg6Var = new tg6(textView, bm.M(90.0f), 0, iwbVar);
        tg6Var.a(nwb.r1(0.21f, textView.getPaint().getColor()), nwb.r1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(tg6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (!starGift.sold_out) {
            final s5b v = s5b.v(i, false);
            final long j = starGift.id;
            final xx9 xx9Var = new xx9(textView, (byte) 12);
            final boolean[] zArr = {false};
            final zu7[] zu7VarArr = {new zu7() {
                @Override
                public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                    int i4;
                    s5b s5bVar;
                    TL_stars.StarGift G;
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0] && i2 == (i4 = dv7.I3) && (G = (s5bVar = s5b.this).G(j)) != null) {
                        zArr2[0] = true;
                        dv7.f(s5bVar.a).n(zu7VarArr[0], i4);
                        xx9Var.a(G);
                    }
                }
            }};
            int i2 = v.a;
            dv7 f = dv7.f(i2);
            zu7 zu7Var = zu7VarArr[0];
            int i3 = dv7.I3;
            f.a(zu7Var, i3);
            TL_stars.StarGift G = v.G(j);
            if (G != null) {
                zArr[0] = true;
                dv7.f(i2).n(zu7VarArr[0], i3);
                xx9Var.a(G);
                return;
            }
            return;
        }
        boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
        int i4 = starGift.availability_remains;
        if (z) {
            if (i4 <= 0) {
                concat = kh6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
            } else {
                concat = kh6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(kh6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
            }
            textView.setText(concat);
            return;
        }
        int i5 = starGift.availability_total;
        if (i4 <= 0) {
            K = kh6.H(',', "Gift2Availability2ValueNone", i5);
        } else {
            K = kh6.K("Gift2Availability4Value", i4, ',', kh6.E(i5, ','));
        }
        textView.setText(K);
    }

    public static void D0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new a7b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
    }

    public static SpannableStringBuilder G0(TL_stars.StarsAmount starsAmount) {
        return H0(starsAmount, 0.777f, ',');
    }

    public static SpannableStringBuilder H0(TL_stars.StarsAmount starsAmount, float f, char c) {
        double d;
        int i;
        if (x0 == null) {
            x0 = new DecimalFormat("0.###", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String str = "";
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            long j = starsAmount.amount;
            if (j % 1000000000 != 0) {
                String format = x0.format(j / 1.0E9d);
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
                spannableStringBuilder.append((CharSequence) str.concat(kh6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(kh6.E(Math.abs(j3), c)));
                DecimalFormat decimalFormat = x0;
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
                spannableStringBuilder.append((CharSequence) str.concat(kh6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder I0(TL_stars.StarsAmount starsAmount, float f, char c) {
        double d;
        int i;
        boolean z;
        if (x0 == null) {
            x0 = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            String format = x0.format(starsAmount.amount / 1.0E9d);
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
                spannableStringBuilder.append((CharSequence) str.concat(kh6.E(Math.abs(j2), c)));
                DecimalFormat decimalFormat = x0;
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
                spannableStringBuilder.append((CharSequence) str.concat(kh6.E(Math.abs(j2), c)));
                return spannableStringBuilder;
            } else {
                if (z) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) (str + bm.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder J0(TL_stars.StarsAmount starsAmount) {
        double d;
        int i;
        String str;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            DecimalFormat decimalFormat = x0;
            if (decimalFormat == null) {
                decimalFormat = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
                x0 = decimalFormat;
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
            spannableStringBuilder.append((CharSequence) str.concat(kh6.E(Math.abs(j2), ',')));
            DecimalFormat decimalFormat2 = x0;
            if (decimalFormat2 == null) {
                decimalFormat2 = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
                x0 = decimalFormat2;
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
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) kh6.M0(2131744674, null));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) kh6.H(',', "Stars", (int) j));
        return spannableStringBuilder;
    }

    public static String K0(long j) {
        String str;
        DecimalFormat decimalFormat = w0;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("0.####", new DecimalFormatSymbols(Locale.US));
            w0 = decimalFormat;
        }
        if (j % 1000000000 != 0) {
            return decimalFormat.format(j / 1.0E9d);
        }
        if (j < 0) {
            str = "-";
        } else {
            str = "";
        }
        return str.concat(kh6.E(Math.abs(j / 1000000000), ','));
    }

    public static String L0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (starsTransaction.stargift_drop_original_details) {
            return kh6.M0(2131744522, null);
        }
        if (starsTransaction.posts_search) {
            return kh6.M0(2131744526, null);
        }
        if (starsTransaction.premium_gift) {
            return kh6.M0(2131744525, null);
        }
        if (starsTransaction.phonegroup_message) {
            if (starsTransaction.reaction) {
                i5 = 2131744534;
            } else {
                i5 = 2131744535;
            }
            return kh6.M0(i5, null);
        } else if (starsTransaction.paid_message) {
            return kh6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        } else {
            if (starsTransaction.floodskip) {
                return kh6.M0(2131744549, null);
            }
            if (!starsTransaction.extended_media.isEmpty()) {
                return kh6.M0(2131744794, null);
            }
            TL_stars.StarsAmount starsAmount = starsTransaction.amount;
            int i6 = starsTransaction.flags;
            if ((131072 & i6) == 0 && (65536 & i6) != 0) {
                return kh6.a0(null, null, 2131744751, fc.J0(starsTransaction.starref_commission_permille));
            }
            if (starsTransaction.stargift != null) {
                if (starsTransaction.stargift_prepaid_upgrade) {
                    return kh6.M0(2131749870, null);
                }
                boolean z2 = starsTransaction.refund;
                boolean z3 = starsTransaction.stargift_auction_bid;
                if (z2) {
                    if (z3) {
                        i4 = 2131749869;
                    } else if (starsAmount.amount > 0) {
                        if (starsTransaction.stargift_upgrade) {
                            i4 = 2131749866;
                        } else {
                            i4 = 2131749867;
                        }
                    } else {
                        i4 = 2131749868;
                    }
                    return kh6.M0(i4, null);
                }
                if (z3) {
                    i3 = 2131749872;
                } else if (starsAmount.amount > 0) {
                    i3 = 2131749871;
                } else if (starsTransaction.stargift_upgrade) {
                    i3 = 2131749863;
                } else {
                    i3 = 2131749864;
                }
                return kh6.M0(i3, null);
            }
            if (starsTransaction.subscription) {
                int i7 = starsTransaction.subscription_period;
                if (i7 == 2592000) {
                    return kh6.M0(2131744753, null);
                }
                if (i7 == 300) {
                    return "5-minute subscription fee";
                }
                if (i7 == 60) {
                    return "Minute subscription fee";
                }
            }
            if ((i6 & 8192) != 0) {
                return kh6.M0(2131744683, null);
            }
            if (starsTransaction.gift) {
                int i8 = 2131744692;
                if (starsTransaction.sent_by != null) {
                    if (bkc.D(xi7.s1(i).X1(Long.valueOf(gi3.n(starsTransaction.sent_by))))) {
                        i8 = 2131744691;
                    }
                    return kh6.M0(i8, null);
                }
                return kh6.M0(2131744692, null);
            }
            String str = starsTransaction.title;
            if (str != null) {
                return str;
            }
            long n = gi3.n(starsTransaction.peer.peer);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i9 != 0) {
                int i10 = njc.t0;
                if (i9 >= 0) {
                    return bkc.r(xi7.s1(i10).X1(Long.valueOf(n)));
                }
                TLRPC.Chat M0 = xi7.s1(i10).M0(Long.valueOf(-n));
                if (M0 == null) {
                    return "";
                }
                return M0.title;
            }
            TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
            if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment) {
                if (!z) {
                    boolean z4 = starsTransaction.refund;
                    TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
                    if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                        i2 = 2131744541;
                        return kh6.M0(i2, null);
                    }
                }
                i2 = 2131744511;
                return kh6.M0(i2, null);
            } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                return kh6.M0(2131744551, null);
            } else {
                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                    return kh6.M0(2131744552, null);
                }
                return kh6.M0(2131744513, null);
            }
        }
    }

    public static SpannableStringBuilder R0(CharSequence charSequence, float f) {
        return S0(charSequence, f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder S0(CharSequence charSequence, float f, float f2, float f3) {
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
        wo2 wo2Var = new wo2(2131231059, 0);
        wo2Var.d = false;
        wo2Var.r = 0.0f;
        wo2Var.s = f2;
        wo2Var.H = f3;
        wo2Var.I = f;
        wo2Var.J = f;
        spannableString.setSpan(wo2Var, 0, spannableString.length() - 1, 33);
        bm.L2(spannableStringBuilder, "💎", "💎️");
        bm.L2(spannableStringBuilder, "💎", "💎 ");
        bm.L2(spannableStringBuilder, spannableString, "💎");
        bm.L2(spannableStringBuilder, "XTR", "XTR ");
        bm.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder T0(CharSequence charSequence) {
        return U0(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder U0(CharSequence charSequence, float f, wo2[] wo2VarArr) {
        return Y0(false, charSequence, f, wo2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder V0(CharSequence charSequence, boolean z) {
        return X0(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder W0(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return X0(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder X0(boolean z, CharSequence charSequence, float f, wo2[] wo2VarArr) {
        return Y0(z, charSequence, f, wo2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder Y0(boolean z, CharSequence charSequence, float f, wo2[] wo2VarArr, float f2, float f3) {
        SpannableStringBuilder spannableStringBuilder;
        String str;
        wo2 wo2Var;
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
        if (wo2VarArr == null || (wo2Var = wo2VarArr[0]) == null) {
            if (z) {
                i = 2131231966;
            } else {
                i = 2131232317;
            }
            wo2Var = new wo2(i, 0);
            if (wo2VarArr != null) {
                wo2VarArr[0] = wo2Var;
            }
        }
        wo2Var.r = 0.0f;
        wo2Var.s = f2;
        wo2Var.H = f3;
        if (z) {
            wo2Var.d = false;
            float f4 = f * 0.2f;
            wo2Var.I = f4;
            wo2Var.J = f4;
        } else {
            wo2Var.I = f;
            wo2Var.J = f;
        }
        spannableString.setSpan(wo2Var, 0, spannableString.length() - 1, 33);
        bm.L2(spannableStringBuilder, "⭐", "⭐️");
        bm.L2(spannableStringBuilder, "⭐", "⭐ ");
        bm.L2(spannableStringBuilder, spannableString, "⭐");
        bm.L2(spannableStringBuilder, "XTR", "XTR ");
        bm.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Z0(boolean z, String str, wo2[] wo2VarArr) {
        wo2 wo2Var;
        int i;
        float f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (wo2VarArr == null || (wo2Var = wo2VarArr[0]) == null) {
            if (z) {
                i = 2131231966;
            } else {
                i = 2131232317;
            }
            wo2Var = new wo2(i, 0);
            if (z) {
                f = 0.222f;
            } else {
                f = 1.13f;
            }
            wo2Var.I = f;
            wo2Var.J = f;
        }
        if (z) {
            wo2Var.d = false;
        }
        if (wo2VarArr != null) {
            wo2VarArr[0] = wo2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(wo2Var, 0, spannableString.length() - 1, 33);
        bm.L2(spannableStringBuilder, "⭐", "⭐️");
        bm.L2(spannableStringBuilder, "⭐", "⭐ ");
        bm.L2(spannableStringBuilder, spannableString, "⭐");
        bm.L2(spannableStringBuilder, "XTR", "XTR ");
        bm.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder a1(TL_stars.StarsAmount starsAmount, String str, wo2[] wo2VarArr) {
        return b1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, wo2VarArr);
    }

    public static android.text.SpannableStringBuilder b1(boolean r5, java.lang.CharSequence r6, float r7, defpackage.wo2[] r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y7b.b1(boolean, java.lang.CharSequence, float, wo2[]):android.text.SpannableStringBuilder");
    }

    public static o6b c1(lf0 lf0Var, ImageReceiver imageReceiver, String str, boolean z) {
        int i;
        int i2 = imageReceiver.d;
        final nm3 nm3Var = new nm3(z, i2, str, imageReceiver, new boolean[1]);
        nm3Var.run();
        dv7 f = dv7.f(i2);
        if (z) {
            i = dv7.a3;
        } else {
            i = dv7.Z2;
        }
        return new o6b(f.h(lf0Var, i, new glc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                nm3 nm3Var2 = nm3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        nm3Var2.run();
                        return;
                    default:
                        nm3Var2.run();
                        return;
                }
            }
        }), dv7.f(i2).h(lf0Var, dv7.A0, new glc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                nm3 nm3Var2 = nm3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        nm3Var2.run();
                        return;
                    default:
                        nm3Var2.run();
                        return;
                }
            }
        }), (byte) 0);
    }

    public static void d1(lf0 lf0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 1000) {
            str = "2⃣";
        } else if (j < 2500) {
            str = "3⃣";
        } else {
            str = "4⃣";
        }
        c1(lf0Var, imageReceiver, str, false);
    }

    public static void e1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = hf4.x(document.thumbs, i, false, null, false);
        imageReceiver.Z(ws5.b(document), bh4.m(i, i, "_"), ws5.c(x, document), bh4.m(i, i, "_"), vr3.d(document.thumbs, nwb.a7, 0.35f, false), 0L, null, null, 0);
    }

    public static void f1(ImageReceiver imageReceiver, TL_stars.StarGift starGift, int i) {
        TLRPC.Document document;
        if (starGift == null) {
            document = null;
        } else {
            document = starGift.getDocument();
        }
        e1(imageReceiver, document, i);
    }

    public static o6b g1(lf0 lf0Var, ImageReceiver imageReceiver, int i) {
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
        return c1(lf0Var, imageReceiver, str, false);
    }

    public static void h1(lf0 lf0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 10000000000L) {
            str = "2⃣";
        } else if (j <= 50000000000L) {
            str = "1⃣";
        } else {
            str = "3⃣";
        }
        c1(lf0Var, imageReceiver, str, true);
    }

    public static void i1(Context context, int i, long j, TL_stories.Boost boost, iwb iwbVar) {
        int i2;
        if (context == null) {
            return;
        }
        vy0 h = op9.h(1, iwbVar, context, false);
        LinearLayout j2 = op9.j(context, 1);
        j2.setPadding(0, bm.M(20.0f), 0, bm.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, k1f.t(-1, 150, 7, 0, 0, 0, 10));
        d7b d7bVar = new d7b(context, 70, 0);
        frameLayout.addView(d7bVar, k1f.c(-1.0f, -1));
        tw4 tw4Var = new tw4(context, 1, 2);
        jw4 jw4Var = tw4Var.b;
        jw4Var.z = nwb.Uk;
        jw4Var.A = nwb.Vk;
        jw4Var.b();
        tw4Var.setStarParticlesView(d7bVar);
        frameLayout.addView(tw4Var, k1f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        tw4Var.setPaused(false);
        TextView textView = new TextView(context);
        bh4.w(textView, nwb.j5, iwbVar, 1, 20.0f);
        textView.setGravity(17);
        vy0[] vy0VarArr = new vy0[1];
        textView.setText(kh6.H(' ', "BoostStars", (int) boost.stars));
        TextView m = js8.m(j2, textView, k1f.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setBackground(nwb.b0(bm.M(20.0f), -6915073));
        m.setTextColor(-1);
        m.setTextSize(1, 11.33f);
        m.setPadding(bm.M(4.0f), 0, bm.M(8.33f), 0);
        m.setGravity(17);
        m.setTypeface(bm.o());
        int i3 = boost.multiplier;
        if (i3 == 0) {
            i3 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(kh6.H(' ', "BoostingBoostsCount", i3)));
        wo2 wo2Var = new wo2(2131231936, 2);
        wo2Var.r = 0.0f;
        wo2Var.s = bm.M(0.66f);
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
        m.setText(spannableStringBuilder);
        j2.addView(m, k1f.t(-2, 20, 17, 20, 4, 20, 4));
        urb urbVar = new urb(context, iwbVar);
        urbVar.o(kh6.M0(2131753613, null), i, j, new a6b(vy0VarArr, j, (byte) 6));
        urbVar.g(kh6.M0(2131753612, null), kh6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = kh6.M0(2131753601, null);
            String M02 = kh6.M0(2131753600, null);
            i2 = 1;
            vv6 vv6Var = new vv6(vy0VarArr, j, boost, (byte) 28);
            vy0VarArr = vy0VarArr;
            urbVar.j(M0, M02, vv6Var);
        } else {
            i2 = 1;
        }
        String M03 = kh6.M0(2131753648, null);
        String format = kh6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = kh6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        urbVar.g(M03, kh6.a0(null, null, 2131742274, objArr), null, null);
        String M04 = kh6.M0(2131753593, null);
        String format3 = kh6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = kh6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        urbVar.g(M04, kh6.a0(null, null, 2131742274, objArr2), null, null);
        j2.addView(urbVar, k1f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        ic6 ic6Var = new ic6(context, iwbVar);
        lxb.X(ic6Var, nwb.z6, iwbVar);
        lxb.G(ic6Var, nwb.Xc, iwbVar);
        ic6Var.setTextSize(i2, 14.0f);
        ic6Var.setText(bm.Q2(kh6.M0(2131744516, null), -1, 0, new ih1(context, (byte) 17), null));
        ic6Var.setGravity(17);
        j2.addView(ic6Var, k1f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        l61 l61Var = new l61(iwbVar, context, true);
        l61Var.i(kh6.M0(2131747497, null), false, true);
        l61Var.setOnClickListener(new g5(vy0VarArr, (byte) 5));
        j2.addView(l61Var, k1f.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.N = j2;
        vy0VarArr[0] = h;
        h.R0 = false;
        h.G();
        e S = LaunchActivity.S();
        if (!bm.R1() && !bm.v1(S)) {
            vy0VarArr[0].U(S);
        }
        tw4Var.setPaused(false);
        vy0VarArr[0].show();
        vy0VarArr[0].n(new jea(tw4Var, (byte) 27));
    }

    public static fca j1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, zkc zkcVar, iwb iwbVar) {
        ik resellAmount;
        jk jkVar = jk.a;
        if (tL_starGiftUnique == null) {
            resellAmount = ik.h(xi7.s1(i).n4.o.f(), jkVar);
        } else if (tL_starGiftUnique.resale_ton_only) {
            resellAmount = tL_starGiftUnique.getResellAmount(jk.b);
        } else {
            resellAmount = tL_starGiftUnique.getResellAmount(jkVar);
        }
        fca fcaVar = new fca(context, iwbVar, i, resellAmount, new jp9(zkcVar, r8, (byte) 14));
        fca[] fcaVarArr = {fcaVar};
        fcaVar.show();
        return fcaVarArr[0];
    }

    public static void k1(Context context, long j, boolean z, final zkc zkcVar, iwb iwbVar) {
        int i;
        int i2;
        CharSequence l;
        vy0[] vy0VarArr;
        long j2;
        boolean z2 = false;
        vy0 h = op9.h(1, iwbVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        l61 l61Var = null;
        textView.setText(kh6.M0(2131747398, null));
        textView.setTextSize(1, 20.0f);
        int i3 = nwb.G6;
        lxb.X(textView, i3, iwbVar);
        linearLayout.addView(textView, k1f.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        c28 c28Var = new c28(context, iwbVar);
        c28Var.setForceForceUseCenter(true);
        c28Var.setText(kh6.M0(2131747399, null));
        c28Var.setLeftPadding(bm.M(36.0f));
        lxb.X(editTextBoldCursor, i3, iwbVar);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = bm.M(16.0f);
        editTextBoldCursor.setPadding(bm.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        lxb.C(editTextBoldCursor, nwb.lg, iwbVar);
        lxb.l(editTextBoldCursor, 36, nwb.mg, iwbVar);
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor.setGravity(i);
        editTextBoldCursor.setOnFocusChangeListener(new av0(c28Var, editTextBoldCursor, (byte) 2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232786);
        linearLayout2.addView(imageView, k1f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, k1f.p(-1, -2, 1.0f, 119));
        c28Var.e(editTextBoldCursor);
        c28Var.addView(linearLayout2, k1f.e(-1, -2, 48));
        linearLayout.addView(c28Var, k1f.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        lxb.X(textView2, nwb.A6, null);
        c28Var.addView(textView2, k1f.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        ic6 ic6Var = new ic6(context, null);
        ic6Var.setText(bm.G2(bm.Q2(kh6.M0(2131747401, null), -1, 0, new ih1(context, (byte) 18), null), true));
        ic6Var.setTextSize(1, 12.0f);
        lxb.X(ic6Var, nwb.z6, iwbVar);
        lxb.G(ic6Var, nwb.Xc, iwbVar);
        linearLayout.addView(ic6Var, k1f.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final l61 i4 = kwb.i(24, iwbVar, context, true);
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 > 0) {
            i2 = 2131747397;
        } else {
            i2 = 2131747403;
        }
        i4.i(kh6.M0(i2, null), false, true);
        linearLayout.addView(i4, k1f.o(-1, 48));
        if (i5 > 0 && z) {
            l61 i6 = kwb.i(24, iwbVar, context, false);
            i6.i(kh6.M0(2131747402, null), false, false);
            linearLayout.addView(i6, k1f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            l61Var = i6;
        }
        h.N = linearLayout;
        final vy0[] vy0VarArr2 = {h};
        if (i5 <= 0) {
            l = "";
        } else {
            l = Long.toString(j);
        }
        editTextBoldCursor.setText(l);
        editTextBoldCursor.addTextChangedListener(new b7b(editTextBoldCursor, c28Var, j, z, i4, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public final boolean onEditorAction(TextView textView3, int i7, KeyEvent keyEvent) {
                if (i7 != 5) {
                    return false;
                }
                boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return true;
                }
                zArr2[0] = true;
                i4.setLoading(true);
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                zkcVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new j6b(editTextBoldCursor2, vy0VarArr2, (byte) 1));
                return true;
            }
        });
        h6b h6bVar = new h6b(zArr, zkcVar, editTextBoldCursor, i4, vy0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i4.setOnClickListener(h6bVar);
        if (l61Var != null) {
            l61 l61Var2 = l61Var;
            h6b h6bVar2 = new h6b(zArr, zkcVar, l61Var2, editTextBoldCursor2, vy0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            vy0VarArr = vy0VarArr2;
            l61Var2.setOnClickListener(h6bVar2);
        } else {
            vy0VarArr = vy0VarArr2;
        }
        vy0VarArr[0].G();
        vy0VarArr[0].setOnDismissListener(new rh4(editTextBoldCursor2, (byte) 3));
        vy0VarArr[0].show();
        e Q = LaunchActivity.Q();
        if (Q instanceof kw1) {
            z2 = ((kw1) Q).ea();
        }
        j6b j6bVar = new j6b(vy0VarArr, editTextBoldCursor2);
        if (z2) {
            j2 = 200;
        } else {
            j2 = 80;
        }
        bm.g3(j6bVar, j2);
    }

    public static defpackage.vy0 l1(final android.content.Context r63, final boolean r64, final long r65, final int r67, final org.telegram.tgnet.tl.TL_stars.StarsTransaction r68, final defpackage.iwb r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y7b.l1(android.content.Context, boolean, long, int, org.telegram.tgnet.tl.TL_stars$StarsTransaction, iwb):vy0");
    }

    public static void m1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, iwb iwbVar) {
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
        l1(activity, false, 0L, i, starsTransaction, iwbVar);
    }

    public static void n1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, iwb iwbVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = xi7.s1(i).y1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        l1(context, false, 0L, i, starsTransaction, iwbVar);
    }

    public static CharSequence t1(CharSequence charSequence, boolean z) {
        wo2[] wo2VarArr;
        imc c;
        if (z && (charSequence instanceof Spanned)) {
            for (wo2 wo2Var : (wo2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), wo2.class)) {
                Drawable drawable = wo2Var.c;
                if (drawable != null && !(drawable instanceof imc) && (c = imc.c(a.b.getResources(), 2131231967, null)) != null) {
                    c.setBounds(wo2Var.c.getBounds());
                    wo2Var.c = c;
                    wo2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public final void E0() {
        r1();
        hf9 hf9Var = this.c;
        if (hf9Var != null && this.V != null && hf9Var.getLayoutParams() != null) {
            int y = k10.y(48.0f, this.c0, -bm.M(8.0f));
            int y2 = k10.y(48.0f, this.d0, -bm.M(8.0f));
            bm.y3(this.c, 0, y, 0, y2);
            hf9 hf9Var2 = this.c;
            int i = -y;
            hf9Var2.setPadding(hf9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
            this.V.A(i, -y2);
        }
    }

    public final void F0(ArrayList arrayList, bic bicVar) {
        boolean z;
        hf9 hf9Var;
        int i;
        o1("FILL_BEFORE");
        cta ctaVar = this.V;
        if (ctaVar != null && ctaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        s5b v = s5b.v(this.currentAccount, false);
        sgc sgcVar = new sgc(-2);
        sgcVar.c = (wb) super.o0(getParentActivity());
        arrayList.add(sgcVar);
        arrayList.add(sgc.k(this.j0));
        l61 l61Var = this.s0;
        if (l61Var != null) {
            if (getMessagesController().n4.H2.f) {
                i = 0;
            } else {
                i = 8;
            }
            l61Var.setVisibility(i);
        }
        arrayList.add(sgc.D(null));
        if (getMessagesController().n4.N2.f) {
            arrayList.add(bc.i(-4, getThemedColor(nwb.jk), eb2.b0(kh6.M0(2131743354, null)), kh6.M0(2131743355, null)));
            arrayList.add(sgc.D(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(sgc.v(kh6.M0(2131744793, null)));
            for (int i2 = 0; i2 < v.v.size(); i2++) {
                int i3 = p7b.b;
                sgc L = sgc.L(p7b.class);
                L.H = (TL_stars.StarsSubscription) v.v.get(i2);
                arrayList.add(L);
            }
            if (v.x) {
                arrayList.add(sgc.q(arrayList.size(), 33));
            } else if (!v.y) {
                sgc c = sgc.c(-3, 2131230874, kh6.M0(2131744792, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(sgc.D(null));
        }
        boolean K = v.K(0);
        this.t0 = K;
        if (K) {
            this.b0 = arrayList.size();
            arrayList.add(sgc.n(this.W, -2));
            if (z && (hf9Var = this.c) != null) {
                hf9Var.removeCallbacks(this.g0);
                this.c.post(this.g0);
            }
        } else {
            arrayList.add(sgc.m(this.h0));
        }
        o1("FILL_AFTER");
    }

    public final void M0(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y7b.M0(int):void");
    }

    public final void N0(Context context) {
        if (xi7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new o7b(context, this.resourceProvider).show();
        }
    }

    public final void O0(Context context) {
        new o7b(context, this.resourceProvider).show();
    }

    public final void P0() {
        s5b.v(this.currentAccount, false).r();
        d25.a1(true, yk0.a(this.currentAccount).b());
    }

    public final void Q0(sgc sgcVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                m41.b0(this).I(2131624224, kh6.M0(2131744749, null), bm.V2(kh6.G((int) sgcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.i0.c(true);
                s5b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                m41.b0(this).Q(2131624012, 36, kh6.a0(null, null, 2131743466, str)).j();
            }
        }
    }

    @Override
    public final View createView(final Context context) {
        boolean z;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i;
        this.H = false;
        this.F = bm.M(238.0f);
        cta ctaVar = new cta(context);
        this.V = ctaVar;
        boolean z2 = true;
        ctaVar.setDebugLoggingEnabled(true);
        this.V.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            jq5 jq5Var = this.parentLayout;
            if (jq5Var != null && ((ActionBarLayout) jq5Var).T0) {
                i = 0;
            } else {
                i = bm.m;
            }
            this.c0 = i;
            this.d0 = bm.n;
        }
        this.V.setGeometry(new sm9(this, (byte) 12));
        this.V.A(-k10.y(48.0f, this.c0, -bm.M(8.0f)), -k10.y(48.0f, this.d0, -bm.M(8.0f)));
        cta ctaVar2 = this.V;
        ctaVar2.getClass();
        this.W = new uy8((byte) 9, context, ctaVar2);
        this.U = new x7b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new uy8((byte) 10, context, this);
        super.createView(context);
        o65 o65Var = this.s;
        getBaseSimpleGlass().j(o65Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new mh0(this, new s6b(o65Var, (byte) 0), (byte) 9);
        FrameLayout frameLayout = this.U.d;
        View view = new View(getParentActivity());
        this.X = view;
        view.setAlpha(0.0f);
        cta ctaVar3 = this.V;
        ctaVar3.addView(this.X, ctaVar3.indexOfChild(frameLayout), k1f.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        w5b w5bVar = new w5b(this, (byte) 0);
        t63 t63Var = t63.h;
        nn0 nn0Var = new nn0(0, w5bVar, t63Var, 380L, false);
        this.Y = nn0Var;
        this.Z = new nn0(1, new w5b(this, (byte) 1), t63Var, 380L, false);
        this.a0 = new nn0(2, new w5b(this, (byte) 2), t63Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.M()) {
            z = false;
        } else {
            z = true;
        }
        nn0Var.a(z, false);
        this.Z.a(this.V.f0, false);
        this.c.j(new c7b(this, (byte) 0));
        r1();
        qm0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(v2e.l(this.resourceProvider));
        c.r(bm.M(9.66f));
        c.s(bm.M(18.0f));
        frameLayout.setBackground(c);
        jq5 jq5Var2 = this.parentLayout;
        if (jq5Var2 != null && ((ActionBarLayout) jq5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        frameLayout2.setClickable(true);
        tw4 tw4Var = new tw4(context, 1, 2);
        this.T = tw4Var;
        jw4 jw4Var = tw4Var.b;
        jw4Var.z = nwb.Uk;
        jw4Var.A = nwb.Vk;
        jw4Var.b();
        this.T.setStarParticlesView(this.e);
        this.S.addView(this.T, k1f.d(190, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        j0(kh6.M0(2131743801, null), bm.G2(bm.Q2(kh6.M0(2131743798, null), -1, 0, new ih1(context, (byte) 15), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        je3 je3Var = new je3();
        je3Var.m = false;
        je3Var.C = false;
        je3Var.o(t63Var);
        je3Var.n(350L);
        this.c.setItemAnimator(je3Var);
        this.c.setOnItemClickListener(new lb9(this, (byte) 12));
        bn4 bn4Var = new bn4(getParentActivity());
        this.i0 = bn4Var;
        this.s.addView(bn4Var, k1f.c(-1.0f, -1));
        s5b v = s5b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, bm.M(24.0f), 0, bm.M(10.0f));
        io ioVar = new io(getParentActivity(), false, true, false);
        this.l0 = ioVar;
        ioVar.setTypeface(bm.o());
        this.l0.setTextSize(bm.M(32.0f));
        this.l0.setGravity(17);
        lxb.U(this.l0, nwb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        et5 et5Var = new et5(42.0f, this.currentAccount, this.l0);
        ia9 ia9Var = new ia9(2131624215, bm.M(42.0f), bm.M(42.0f));
        ImageReceiver imageReceiver = et5Var.b;
        imageReceiver.g0(ia9Var);
        imageReceiver.M(2);
        et5Var.f = false;
        et5Var.h = -bm.M(3.0f);
        this.k0.setSpan(et5Var, 0, 1, 33);
        this.j0.addView(this.l0, k1f.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.m0 = textView;
        textView.setTextSize(1, 14.0f);
        this.m0.setGravity(17);
        this.m0.setText(kh6.M0(2131742281, null));
        lxb.X(this.m0, nwb.z6, this.resourceProvider);
        this.j0.addView(this.m0, k1f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout3 = new FrameLayout(getParentActivity());
        i46 i46Var = new i46((byte) 28, getParentActivity(), this);
        this.o0 = i46Var;
        frameLayout3.addView(i46Var);
        l61 l61Var = new l61(this.resourceProvider, getParentActivity(), true);
        this.p0 = l61Var;
        l61Var.f();
        this.p0.i("", false, true);
        this.p0.setOnClickListener(new View.OnClickListener(this) {
            public final y7b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                y7b y7bVar = this.b;
                switch (b) {
                    case 0:
                        y7bVar.N0(context2);
                        return;
                    default:
                        y7bVar.O0(context2);
                        return;
                }
            }
        });
        this.o0.addView(this.p0, k1f.e(-1, 48, 119));
        bxb bxbVar = new bxb((byte) 19, getParentActivity(), this);
        this.q0 = bxbVar;
        frameLayout3.addView(bxbVar);
        l61 l61Var2 = new l61(this.resourceProvider, getParentActivity(), true);
        this.r0 = l61Var2;
        l61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new wo2(2131231986, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) kh6.M0(2131744555, null));
        this.r0.i(spannableStringBuilder, false, true);
        this.r0.setOnClickListener(new View.OnClickListener(this) {
            public final y7b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                y7b y7bVar = this.b;
                switch (b) {
                    case 0:
                        y7bVar.N0(context2);
                        return;
                    default:
                        y7bVar.O0(context2);
                        return;
                }
            }
        });
        this.q0.addView(this.r0, k1f.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        l61 l61Var3 = new l61(this.resourceProvider, getParentActivity(), true);
        this.n0 = l61Var3;
        l61Var3.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new wo2(2131231982, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) kh6.M0(2131744612, null));
        this.n0.i(spannableStringBuilder2, false, true);
        this.n0.setOnClickListener(new View.OnClickListener(this) {
            public final y7b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                y7b y7bVar = this.b;
                switch (b) {
                    case 0:
                        y7bVar.presentFragment(new ju0(0, y7bVar.getUserConfig().e()));
                        return;
                    default:
                        y7bVar.P0();
                        return;
                }
            }
        });
        this.q0.addView(this.n0, k1f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.j0.addView(frameLayout3, k1f.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        l61 l61Var4 = new l61(this.resourceProvider, getParentActivity(), false);
        this.s0 = l61Var4;
        l61Var4.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new wo2(2131231899, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) kh6.M0(2131743799, null));
        this.s0.i(spannableStringBuilder3, false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) {
            public final y7b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                y7b y7bVar = this.b;
                switch (b) {
                    case 0:
                        y7bVar.presentFragment(new ju0(0, y7bVar.getUserConfig().e()));
                        return;
                    default:
                        y7bVar.P0();
                        return;
                }
            }
        });
        this.j0.addView(this.s0, k1f.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        p1();
        zb zbVar = this.v0;
        if (zbVar != null) {
            zbVar.O(false);
        }
        tu0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = tu0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (v.m().amount <= 0 || h == null || (tL_starsRevenueStatus = h.status) == null || !tL_starsRevenueStatus.overall_revenue.positive()) {
            z2 = false;
        }
        q1(z2, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.y3;
        int i4 = dv7.D3;
        int i5 = dv7.C3;
        if (i == i5 || i == i4 || i == i3) {
            o1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            u0();
            zb zbVar = this.v0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            h0();
        } else if (i == i5) {
            s5b v = s5b.v(this.currentAccount, false);
            if (this.t0 != v.K(0)) {
                this.t0 = v.K(0);
                u0();
                zb zbVar2 = this.v0;
                if (zbVar2 != null) {
                    zbVar2.O(false);
                }
                h0();
            }
        } else if (i == i4) {
            zb zbVar3 = this.v0;
            if (zbVar3 != null) {
                zbVar3.O(true);
            }
        } else if (i == dv7.B3) {
            p1();
        } else if (i == dv7.F3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            p1();
        }
    }

    @Override
    public final void h0() {
        cta ctaVar;
        o1("RESTORE_BEFORE");
        super.h0();
        if (this.f0 && (ctaVar = this.V) != null && this.b0 != -1) {
            ctaVar.a();
        }
        this.f0 = false;
        o1("RESTORE_AFTER");
    }

    @Override
    public final void i0() {
        this.s.addView(this.V, k1f.c(-1.0f, -1));
        this.V.v(this.c, new w5b(this, (byte) 3));
        cta ctaVar = this.V;
        x7b x7bVar = this.U;
        ctaVar.y(x7bVar, x7bVar.b, new zma((byte) 14));
        this.V.z(this.U.d);
        this.U.d.setLayoutParams(k1f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        E0();
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        cta ctaVar = this.V;
        if (ctaVar == null || motionEvent == null || ctaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.b.b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final mf9 k0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new mq8(this, (byte) 26), getResourceProvider(), (byte) 4);
        this.v0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override
    public final ra6 l0(Context context) {
        cta ctaVar = this.V;
        ctaVar.getClass();
        return new nh2((Object) ctaVar, (byte) 5);
    }

    @Override
    public final o3b m0() {
        return new d7b(getParentActivity(), 75, 1);
    }

    @Override
    public final View o0(Context context) {
        throw null;
    }

    public final void o1(String str) {
        boolean z;
        int top;
        if (this.V != null) {
            StringBuilder p = js8.p("Stars event=", str, " row=");
            p.append(this.b0);
            p.append(" hasTransactions=");
            p.append(this.t0);
            p.append(" savedPosition=");
            p.append(this.Q);
            p.append(" savedOffset=");
            p.append(this.R);
            p.append(" savedPinned=");
            p.append(this.f0);
            p.append(" boundaryAttached=");
            uy8 uy8Var = this.W;
            int i = 0;
            if (uy8Var != null && uy8Var.getParent() != null) {
                z = true;
            } else {
                z = false;
            }
            p.append(z);
            p.append(" boundaryTop=");
            uy8 uy8Var2 = this.W;
            if (uy8Var2 == null) {
                top = 0;
            } else {
                top = uy8Var2.getTop();
            }
            p.append(top);
            p.append(" boundaryHeight=");
            uy8 uy8Var3 = this.W;
            if (uy8Var3 != null) {
                i = uy8Var3.getHeight();
            }
            p.append(i);
            Log.d("SiblingScroll", p.toString());
            cta ctaVar = this.V;
            if (!ctaVar.a) {
                return;
            }
            ctaVar.b = Math.max(ctaVar.b, 30);
            ctaVar.f(str, null, 0, 0, true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        dv7.f(this.currentAccount).b(this, dv7.y3);
        dv7.f(this.currentAccount).b(this, dv7.B3);
        dv7.f(this.currentAccount).b(this, dv7.C3);
        dv7.f(this.currentAccount).b(this, dv7.D3);
        dv7.f(this.currentAccount).b(this, dv7.F3);
        s5b.v(this.currentAccount, false).Q(true);
        s5b.v(this.currentAccount, false).P();
        s5b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        hf9 hf9Var = this.c;
        if (hf9Var != null) {
            hf9Var.removeCallbacks(this.g0);
        }
        super.onFragmentDestroy();
        dv7.f(this.currentAccount).n(this, dv7.y3);
        dv7.f(this.currentAccount).n(this, dv7.B3);
        dv7.f(this.currentAccount).n(this, dv7.C3);
        dv7.f(this.currentAccount).n(this, dv7.D3);
        dv7.f(this.currentAccount).n(this, dv7.F3);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        E0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        tw4 tw4Var = this.T;
        if (tw4Var != null) {
            tw4Var.setPaused(true);
            this.T.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        tw4 tw4Var = this.T;
        if (tw4Var != null) {
            tw4Var.setPaused(false);
            this.T.setDialogVisible(false);
        }
    }

    public final void p1() {
        int i;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        s5b v = s5b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) H0(v.m(), 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        l61 l61Var = this.p0;
        if (v.m().amount > 0) {
            i = 2131744740;
        } else {
            i = 2131744741;
        }
        l61Var.i(kh6.M0(i, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = tu0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        q1(z, true);
    }

    @Override
    public final float q0() {
        hf9 hf9Var = this.c;
        if (hf9Var == null) {
            return 0.0f;
        }
        return hf9Var.getY();
    }

    public final void q1(final boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        this.u0 = z;
        i46 i46Var = this.o0;
        float f3 = 1.0f;
        int i2 = 0;
        if (z2) {
            i46Var.setVisibility(0);
            this.q0.setVisibility(0);
            ViewPropertyAnimator animate = this.o0.animate();
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            animate.alpha(f2).withEndAction(new Runnable(this) {
                public final y7b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    y7b y7bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                y7bVar.o0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                y7bVar.q0.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            ViewPropertyAnimator animate2 = this.q0.animate();
            if (!z) {
                f3 = 0.0f;
            }
            animate2.alpha(f3).withEndAction(new Runnable(this) {
                public final y7b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    y7b y7bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                y7bVar.o0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                y7bVar.q0.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            return;
        }
        i46Var.animate().cancel();
        this.q0.animate().cancel();
        bxb bxbVar = this.q0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        bxbVar.setAlpha(f);
        i46 i46Var2 = this.o0;
        if (z) {
            f3 = 0.0f;
        }
        i46Var2.setAlpha(f3);
        bxb bxbVar2 = this.q0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        bxbVar2.setVisibility(i);
        i46 i46Var3 = this.o0;
        if (z) {
            i2 = 8;
        }
        i46Var3.setVisibility(i2);
    }

    @Override
    public final View r0() {
        return this.V;
    }

    public final void r1() {
        if (this.X == null) {
            return;
        }
        int M = bm.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.X.setLayoutParams(layoutParams);
        }
        s1();
    }

    @Override
    public final void s0(boolean z) {
        nn0 nn0Var = this.a0;
        if (nn0Var != null && nn0Var.f != z) {
            nn0Var.a(z, true);
        }
    }

    public final void s1() {
        float f;
        View view = this.X;
        if (view == null) {
            return;
        }
        nn0 nn0Var = this.Y;
        float f2 = 0.0f;
        if (nn0Var == null) {
            f = 0.0f;
        } else {
            f = nn0Var.e;
        }
        nn0 nn0Var2 = this.Z;
        if (nn0Var2 != null) {
            f2 = nn0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * bm.M(44.0f)));
    }

    @Override
    public final void u0() {
        boolean z;
        o1("SAVE_BEFORE");
        super.u0();
        cta ctaVar = this.V;
        if (ctaVar != null && ctaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        hf9 hf9Var = this.c;
        if (hf9Var != null && this.Q >= 0) {
            this.R -= hf9Var.getPaddingTop();
        }
        o1("SAVE_AFTER");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
