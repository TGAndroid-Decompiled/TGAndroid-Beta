package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StrikethroughSpan;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public abstract class wz7 {
    public static final HashMap a = new HashMap();
    public static final int[] b = {3000, 3000, 4000, 5000, 10000, 15000, 30000, 60000};
    public static final int[] c = {5000, 10000, 15000, 30000, 60000, 120000, 180000, 300000};

    public static void a(az7 az7Var, String str, TL_stars.StarGiftAttribute starGiftAttribute) {
        if (starGiftAttribute == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String u1 = m2b.u1(starGiftAttribute.rarity, numArr);
        zqb zqbVar = az7Var.U1;
        String str2 = starGiftAttribute.name;
        if (TextUtils.isEmpty(u1)) {
            u1 = null;
        }
        zqbVar.f(str, str2, u1, null, numArr[0]);
    }

    public static void b(az7 az7Var, TL_stars.StarGift starGift) {
        a(az7Var, fg6.M0(2131750341, null), (TL_stars.starGiftAttributeModel) x4b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
        a(az7Var, fg6.M0(2131750334, null), (TL_stars.starGiftAttributePattern) x4b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
        a(az7Var, fg6.M0(2131750342, null), (TL_stars.starGiftAttributeBackdrop) x4b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
    }

    public static void c(az7 az7Var, long j, int i, nvb nvbVar) {
        zqb zqbVar = az7Var.U1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            zqbVar.g(fg6.M0(2131749529, null), TextUtils.concat(k(q(i, j)), " ", d61.b(i(i), null, nvbVar, null)), null, null);
        }
        zqbVar.g(fg6.M0(2131749486, null), k(j - q(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, final TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, final nvb nvbVar, kza kzaVar, h41 h41Var, final lza lzaVar, final mza mzaVar) {
        final long j2;
        TLRPC.InputPeer inputPeer;
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            final long e = uic.h(i).e();
            if (j != 0 && j != e) {
                j2 = j;
            } else {
                j2 = 0;
            }
            int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i2 != 0) {
                inputPeer = qh7.s1(i).j1(j2);
            } else {
                inputPeer = null;
            }
            if (i2 == 0 || inputPeer != null) {
                final long j3 = tL_starGiftUnique.getResellAmount(dk.b).b;
                long A = c.D(i).A();
                if (A < j3 && y55.c(i)) {
                    kzaVar.a(Boolean.TRUE);
                    uz7 uz7Var = new uz7(kzaVar, A, j3, context, i, nvbVar, tL_starGiftUnique, j, tL_textWithEntities, z, h41Var, lzaVar, mzaVar);
                    boolean z2 = j21.a;
                    ox4 ox4Var = new ox4(uz7Var, (byte) 4);
                    TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                    tL_payments_getStarsRevenueStats.ton = true;
                    tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                    ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new nf(ox4Var, (byte) 29));
                } else if (!az7.T0(context, i, nvbVar, j3, 2131749568)) {
                } else {
                    TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
                    buystargiftonchain.slug = tL_starGiftUnique.slug;
                    buystargiftonchain.expected_amount = j3;
                    buystargiftonchain.peer = inputPeer;
                    buystargiftonchain.message = tL_textWithEntities;
                    buystargiftonchain.show_name = z;
                    final String j4 = j(tL_starGiftUnique);
                    r(context, i, buystargiftonchain, Boolean.valueOf(tL_starGiftUnique.fixed_sale), nvbVar, kzaVar, h41Var, new fkc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            int i3;
                            String str;
                            z65 z65Var = (z65) obj;
                            Boolean bool = (Boolean) obj2;
                            boolean booleanValue = bool.booleanValue();
                            long j5 = j3;
                            Context context2 = context;
                            nvb nvbVar2 = nvbVar;
                            if (!booleanValue && z65Var.b != j5) {
                                wz7.t(context2, nvbVar2, fg6.M0(wz7.f(bool, 2131749595, 2131749594, 2131749594), null), bool);
                                return;
                            }
                            z65Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                            long j6 = z65Var.b;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            z65Var.i = tL_starGiftUnique2;
                            int i4 = i;
                            az7 az7Var = new az7(context2, i4, tL_starGiftUnique2, nvbVar2);
                            String M0 = fg6.M0(2131749613, null);
                            if (bool.booleanValue()) {
                                i3 = 2131749614;
                            } else {
                                i3 = 2131749615;
                            }
                            String a0 = fg6.a0(null, null, 2131749573, ck.j(j5, dk.b).d());
                            String str2 = j4;
                            az7Var.b1(ul.U2(fg6.a0(null, null, i3, str2, a0)), M0);
                            String M02 = fg6.M0(2131749489, null);
                            SpannableStringBuilder n = wz7.n(j5);
                            zqb zqbVar = az7Var.U1;
                            zqbVar.g(M02, n, null, null);
                            if (j6 > j5) {
                                zqbVar.g(fg6.M0(2131749494, null), wz7.k(j6 - j5), null, null);
                            }
                            long j7 = j2;
                            if (j7 != 0) {
                                zqbVar.g(fg6.M0(2131742613, null), ai3.k(i4, j7), null, null);
                                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                    k97.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                    str = null;
                                    zqbVar.g(fg6.M0(2131748347, null), yx3.m(spannableStringBuilder, null, false, null, 0), null, null);
                                } else {
                                    str = null;
                                }
                            } else {
                                str = null;
                                zqbVar.g(fg6.M0(2131749486, null), str2, null, null);
                            }
                            wz7.b(az7Var, tL_starGiftUnique2);
                            az7Var.Y0(fg6.M0(2131749616, str));
                            az7Var.l2 = 2131749568;
                            az7Var.Z0(z65Var);
                            az7Var.X0(new a00(lzaVar, tL_starGiftUnique2, j7, str2, i4), new be2(tL_starGiftUnique2, str2, mzaVar, i4, j7, e), new lz7(context2, i4, nvbVar2, az7Var, bool, (byte) 0));
                            az7Var.show();
                        }
                    });
                }
            }
        }
    }

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final nvb nvbVar, final kza kzaVar, final h41 h41Var, final lza lzaVar, final mza mzaVar) {
        int i2;
        final long j2;
        final TLRPC.InputPeer inputPeer;
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && j >= 0) {
            final long e = uic.h(i).e();
            if (i2 != 0 && j != e) {
                j2 = j;
            } else {
                j2 = 0;
            }
            int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i3 != 0) {
                inputPeer = qh7.s1(i).j1(j2);
            } else {
                inputPeer = null;
            }
            if (i3 == 0 || inputPeer != null) {
                String str = tL_starGiftUnique.slug;
                HashMap hashMap = a;
                Long l = (Long) hashMap.get(i + "_" + str);
                if (l != null) {
                    if (SystemClock.elapsedRealtime() - l.longValue() > 600000) {
                        hashMap.remove(i + "_" + str);
                    } else {
                        t(context, nvbVar, fg6.M0(2131749382, null), null);
                        return;
                    }
                }
                final long a2 = tL_starGiftUnique.getResellAmount(dk.a).a();
                final String j3 = j(tL_starGiftUnique);
                s(i, tL_starGiftUnique, inputPeer, tL_textWithEntities, z, 0L, kzaVar, new fkc() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String str2;
                        String str3;
                        ?? r10;
                        String a0;
                        char c2;
                        String str4;
                        z65 z65Var = (z65) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final Context context2 = context;
                        final int i4 = i;
                        final nvb nvbVar2 = nvbVar;
                        h41 h41Var2 = h41Var;
                        final long j4 = j2;
                        if (z65Var == null) {
                            wz7.x(context2, i4, nvbVar2, h41Var2, tL_error, j4);
                        } else if (!az7.T0(context2, i4, nvbVar2, z65Var.b, 2131749568)) {
                        } else {
                            long j5 = z65Var.b;
                            final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            final az7 az7Var = new az7(context2, i4, tL_starGiftUnique2, nvbVar2);
                            long j6 = a2;
                            String H = fg6.H(',', "Stars", (int) j6);
                            String a02 = fg6.a0(null, null, 2131749573, ck.j(j5, dk.b).d());
                            String M0 = fg6.M0(2131749386, null);
                            int i5 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                            String str5 = j3;
                            if (i5 != 0) {
                                Object[] objArr = {str5, H, a02, ai3.r(i4, j4)};
                                str2 = a02;
                                str3 = H;
                                r10 = 0;
                                a0 = fg6.a0(null, null, 2131749387, objArr);
                            } else {
                                str2 = a02;
                                str3 = H;
                                r10 = 0;
                                a0 = fg6.a0(null, null, 2131749388, str5, str3, str2);
                            }
                            az7Var.b1(ul.U2(a0), M0);
                            String M02 = fg6.M0(2131749489, r10);
                            SpannableStringBuilder b1 = c7b.b1(false, "⭐️ ".concat(fg6.E(j6, ',')), 0.8f, r10);
                            zqb zqbVar = az7Var.U1;
                            zqbVar.g(M02, b1, r10, r10);
                            zqbVar.g(fg6.M0(2131749375, r10), wz7.n(j5), r10, r10);
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (i5 != 0) {
                                zqbVar.g(fg6.M0(2131742613, r10), ai3.k(i4, j4), r10, r10);
                                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                    k97.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                    str4 = null;
                                    c2 = 0;
                                    zqbVar.g(fg6.M0(2131748347, null), yx3.m(spannableStringBuilder, null, false, null, 0), null, null);
                                } else {
                                    str4 = null;
                                    c2 = 0;
                                }
                            } else {
                                ?? r12 = r10;
                                c2 = 0;
                                zqbVar.g(fg6.M0(2131749486, r12), str5, r12, r12);
                                str4 = r12;
                            }
                            wz7.b(az7Var, tL_starGiftUnique2);
                            Object[] objArr2 = new Object[1];
                            objArr2[c2] = str3;
                            az7Var.a1(fg6.a0(str4, str4, 2131749378, objArr2));
                            Object[] objArr3 = new Object[1];
                            objArr3[c2] = str2;
                            az7Var.Y0(fg6.a0(str4, str4, 2131749376, objArr3));
                            az7Var.l2 = 2131749568;
                            az7Var.Z0(z65Var);
                            TLRPC.InputPeer inputPeer2 = inputPeer;
                            boolean z2 = z;
                            long j7 = j;
                            kza kzaVar2 = kzaVar;
                            lza lzaVar2 = lzaVar;
                            mza mzaVar2 = mzaVar;
                            az7Var.s2 = new qz7(i4, tL_starGiftUnique2, inputPeer2, tL_textWithEntities2, z2, j5, az7Var, context2, j7, nvbVar2, kzaVar2, h41Var2, lzaVar2, mzaVar2, j4);
                            final long j8 = e;
                            az7Var.X0(new ce2(i4, tL_starGiftUnique2, j4, j8, lzaVar2, str5, (byte) 6), new uq2(i4, tL_starGiftUnique2, str5, mzaVar2), new mkc() {
                                @Override
                                public final void a(Object obj3) {
                                    long j9;
                                    String str6 = (String) obj3;
                                    boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                    int i6 = i4;
                                    long j10 = j4;
                                    if (equals) {
                                        TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                        wz7.p(i6, tL_starGiftUnique3.slug, true);
                                        String str7 = tL_starGiftUnique3.slug;
                                        if (j10 != 0) {
                                            j9 = j10;
                                        } else {
                                            j9 = j8;
                                        }
                                        yt7 f = yt7.f(i6);
                                        oz7 oz7Var = new oz7(r0, f);
                                        sz7 sz7Var = new sz7(str7, i6, j9, oz7Var);
                                        ut7[] ut7VarArr = {sz7Var};
                                        f.a(sz7Var, 1);
                                        ul.f3(oz7Var, 600000L);
                                    }
                                    wz7.x(context2, i6, nvbVar2, az7Var.j(), str6, j10);
                                }
                            });
                            az7Var.show();
                        }
                    }
                });
            }
        }
    }

    public static int f(Boolean bool, int i, int i2, int i3) {
        if (bool == null) {
            return i3;
        }
        if (bool.booleanValue()) {
            return i2;
        }
        return i;
    }

    public static boolean g(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && !tL_starGiftUnique.resale_ton_only && !o(tL_starGiftUnique) && !tL_starGiftUnique.onchain_sale && !tL_starGiftUnique.fixed_sale && j >= 0) {
            yr yrVar = qh7.s1(i).n4;
            if (yrVar.x.f && yrVar.x0.f && tL_starGiftUnique.getResellAmount(dk.a).a() > 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int h(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique != null && (tL_starGiftUnique.flags & 1048576) != 0 && (i = tL_starGiftUnique.fee_bps) >= 0) {
            return i;
        }
        return -1;
    }

    public static String i(int i) {
        BigDecimal stripTrailingZeros;
        StringBuilder sb = new StringBuilder();
        BigDecimal movePointLeft = new BigDecimal(i).movePointLeft(2);
        if (movePointLeft.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = movePointLeft.stripTrailingZeros();
        }
        sb.append(stripTrailingZeros.toPlainString());
        sb.append("%");
        return sb.toString();
    }

    public static String j(TL_stars.StarGift starGift) {
        StringBuilder sb = new StringBuilder();
        sb.append(starGift.title);
        sb.append(" #");
        return ez6.m(starGift.num, ',', sb);
    }

    public static SpannableStringBuilder k(long j) {
        return c7b.b1(true, "⭐️ ".concat(ck.j(j, dk.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder l(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String m(long j) {
        return fg6.a0(null, null, 2131749573, c.s(j, false));
    }

    public static SpannableStringBuilder n(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k(j));
        String y = y(j);
        if (y != null) {
            spannableStringBuilder.append((CharSequence) " (~").append((CharSequence) y).append((CharSequence) ")");
        }
        return spannableStringBuilder;
    }

    public static boolean o(TL_stars.StarGift starGift) {
        ArrayList<TL_stars.StarsAmount> arrayList;
        if (z(starGift) && (arrayList = starGift.resell_amount) != null && !arrayList.isEmpty()) {
            return true;
        }
        return false;
    }

    public static void p(int i, String str, boolean z) {
        HashMap hashMap = a;
        if (z) {
            hashMap.put(i + "_" + str, Long.valueOf(SystemClock.elapsedRealtime()));
            return;
        }
        hashMap.remove(i + "_" + str);
    }

    public static long q(int i, long j) {
        if (j <= 0 || i <= 0) {
            return 0L;
        }
        long j2 = i;
        return (((j % 10000) * j2) / 10000) + ((j / 10000) * j2);
    }

    public static void r(Context context, int i, TLMethod tLMethod, Boolean bool, nvb nvbVar, mkc mkcVar, h41 h41Var, fkc fkcVar) {
        mkcVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new sc((byte) 0), new gm4(mkcVar, context, i, nvbVar, h41Var, bool, fkcVar));
    }

    public static void s(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, kza kzaVar, fkc fkcVar) {
        TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
        buystargiftonchain.slug = tL_starGiftUnique.slug;
        buystargiftonchain.expected_amount = j;
        buystargiftonchain.peer = inputPeer;
        buystargiftonchain.message = tL_textWithEntities;
        buystargiftonchain.show_name = z;
        if (kzaVar != null) {
            kzaVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(buystargiftonchain, new sc((byte) 0), new p(kzaVar, fkcVar, tL_starGiftUnique, (byte) 24), 2);
    }

    public static void t(Context context, nvb nvbVar, String str, Boolean bool) {
        int i;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        if (bool == null) {
            i = 2131689472;
        } else if (bool.booleanValue()) {
            i = 2131749580;
        } else {
            i = 2131749581;
        }
        String M0 = fg6.M0(i, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = str;
        f10.u(null, 2131747506, alertDialog$Builder, null);
    }

    public static void u(Context context, int i, nvb nvbVar, h41 h41Var, String str, Boolean bool) {
        String M0;
        str.getClass();
        boolean z = true;
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1717805896:
                if (str.equals("STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1626727958:
                if (str.equals("STARGIFT_ONCHAIN_OFFER_ALREADY_ACTIVE")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1550281532:
                if (str.equals("STARGIFT_ONCHAIN_ITEM_NOT_FOUND")) {
                    c2 = 2;
                    break;
                }
                break;
            case -1397183452:
                if (str.equals("STARGIFT_ONCHAIN_SALE_ACTIVE")) {
                    c2 = 3;
                    break;
                }
                break;
            case -1031391897:
                if (str.equals("STARGIFT_ONCHAIN_PRICE_INVALID")) {
                    c2 = 4;
                    break;
                }
                break;
            case -982862327:
                if (str.equals("STARGIFT_ONCHAIN_SALE_INACTIVE")) {
                    c2 = 5;
                    break;
                }
                break;
            case -783781934:
                if (str.equals("WALLET_UNLOCK_FAILED")) {
                    c2 = 6;
                    break;
                }
                break;
            case -736586726:
                if (str.equals("STARGIFT_ONCHAIN_SALE_DISABLED")) {
                    c2 = 7;
                    break;
                }
                break;
            case -530436904:
                if (str.equals("WALLET_SEND_UNCERTAIN")) {
                    c2 = '\b';
                    break;
                }
                break;
            case -456249281:
                if (str.equals("WALLET_CREATING")) {
                    c2 = '\t';
                    break;
                }
                break;
            case -351457906:
                if (str.equals("WALLET_SEND_FAILED")) {
                    c2 = '\n';
                    break;
                }
                break;
            case -53543396:
                if (str.equals("TRANSACTION_CREATION_FAILED")) {
                    c2 = 11;
                    break;
                }
                break;
            case 39400720:
                if (str.equals("LOCAL_STORAGE_ERROR")) {
                    c2 = '\f';
                    break;
                }
                break;
            case 86960902:
                if (str.equals("WALLET_TRANSFER_SEND_FAILED")) {
                    c2 = '\r';
                    break;
                }
                break;
            case 185207802:
                if (str.equals("PEER_INVALID")) {
                    c2 = 14;
                    break;
                }
                break;
            case 239979146:
                if (str.equals("WALLET_UNSUPPORTED_SEND_MODE")) {
                    c2 = 15;
                    break;
                }
                break;
            case 295652781:
                if (str.equals("STARGIFT_ONCHAIN_NOT_OWNER")) {
                    c2 = 16;
                    break;
                }
                break;
            case 435284510:
                if (str.equals("PASSCODE_FAILED")) {
                    c2 = 17;
                    break;
                }
                break;
            case 505128103:
                if (str.equals("STARGIFT_ONCHAIN_NOT_MINTED")) {
                    c2 = 18;
                    break;
                }
                break;
            case 762477967:
                if (str.equals("STARGIFT_ONCHAIN_OFFER_NOT_ACTIVE")) {
                    c2 = 19;
                    break;
                }
                break;
            case 1055614266:
                if (str.equals("STARGIFT_ONCHAIN_SELF_PURCHASE")) {
                    c2 = 20;
                    break;
                }
                break;
            case 1149363434:
                if (str.equals("WALLET_UNAVAILABLE")) {
                    c2 = 21;
                    break;
                }
                break;
            case 1860388416:
                if (str.equals("WALLET_SEND_CANCELLED")) {
                    c2 = 22;
                    break;
                }
                break;
            case 1937178819:
                if (str.equals("STARGIFT_ONCHAIN_NOT_FOR_SALE")) {
                    c2 = 23;
                    break;
                }
                break;
            case 2042734116:
                if (str.equals("STARGIFT_ONCHAIN_PRICE_CHANGED")) {
                    c2 = 24;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                M0 = fg6.M0(2131749552, null);
                break;
            case 1:
                M0 = fg6.M0(2131749554, null);
                break;
            case 2:
            case 23:
                M0 = fg6.M0(f(bool, 2131749602, 2131749601, 2131749601), null);
                break;
            case 3:
                M0 = fg6.M0(f(bool, 2131749591, 2131749590, 2131749590), null);
                break;
            case 4:
                yr yrVar = qh7.s1(i).n4;
                long f = yrVar.q.f();
                long f2 = yrVar.r.f();
                if (f > 0 && f2 > f) {
                    M0 = fg6.a0(null, null, 2131749592, m(f), m(f2));
                } else {
                    M0 = fg6.M0(2131749593, null);
                }
                z = false;
                break;
            case 5:
                M0 = fg6.M0(f(bool, 2131749587, 2131749586, 2131749586), null);
                break;
            case 6:
            case '\f':
                M0 = fg6.M0(2131742716, null);
                break;
            case 7:
                M0 = fg6.M0(f(bool, 2131749589, 2131749588, 2131749588), null);
                z = false;
                break;
            case '\b':
                M0 = fg6.M0(2131749582, null);
                z = false;
                break;
            case '\t':
                M0 = fg6.M0(2131749577, null);
                break;
            case '\n':
            case '\r':
                M0 = fg6.M0(2131749583, null);
                z = false;
                break;
            case 11:
                M0 = fg6.M0(2131749579, null);
                break;
            case 14:
                M0 = fg6.M0(f(bool, 2131749604, 2131749603, 2131749603), null);
                z = false;
                break;
            case 15:
                M0 = fg6.M0(2131749578, null);
                z = false;
                break;
            case 16:
                M0 = fg6.M0(f(bool, 2131749598, 2131749597, 2131749598), null);
                z = false;
                break;
            case 17:
            case 22:
                return;
            case 18:
                M0 = fg6.M0(f(bool, 2131749600, 2131749599, 2131749599), null);
                z = false;
                break;
            case 19:
                M0 = fg6.M0(2131749596, null);
                break;
            case 20:
                M0 = fg6.M0(f(bool, 2131749585, 2131749584, 2131749584), null);
                z = false;
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
                String M02 = fg6.M0(2131749463, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M02;
                wdVar.U = fg6.M0(f(bool, 2131749576, 2131749575, 2131749575), null);
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder.j(fg6.M0(2131749498, null), new ts7((byte) 7));
                alertDialog$Builder.o();
                return;
            case 24:
                M0 = fg6.M0(f(bool, 2131749595, 2131749594, 2131749594), null);
                z = false;
                break;
            default:
                if (h41Var != null) {
                    h41Var.f0(str, false);
                    return;
                } else {
                    h41.c0(str);
                    return;
                }
        }
        if (z && h41Var != null) {
            h41Var.t(M0, nvbVar).j();
        } else {
            t(context, nvbVar, M0, bool);
        }
    }

    public static void v(Context context, int i, nvb nvbVar, h41 h41Var, TLRPC.TL_error tL_error, Boolean bool) {
        u(context, i, nvbVar, h41Var, (tL_error == null || (r10 = tL_error.text) == null) ? "NULL_ERROR" : "NULL_ERROR", bool);
    }

    public static void w(TL_stars.StarGift starGift, String str) {
        ul.e3(new sj7(starGift, str, (byte) 25));
    }

    public static void x(android.content.Context r8, int r9, defpackage.nvb r10, defpackage.h41 r11, java.lang.Object r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz7.x(android.content.Context, int, nvb, h41, java.lang.Object, long):void");
    }

    public static String y(long j) {
        double f = ck.j(j, dk.b).f();
        if (f <= 0.0d) {
            return null;
        }
        gj0.h();
        return gj0.f("USD", 2, (long) (f * 100.0d), false);
    }

    public static boolean z(TL_stars.StarGift starGift) {
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            if (tL_starGiftUnique.onchain_sale || tL_starGiftUnique.fixed_sale) {
                return true;
            }
            return false;
        }
        return false;
    }
}
