package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StrikethroughSpan;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public abstract class w18 {
    public static final HashMap a = new HashMap();
    public static final int[] b = {3000, 3000, 4000, 5000, 10000, 15000, 30000, 60000};
    public static final int[] c = {5000, 10000, 15000, 30000, 60000, 120000, 180000, 300000};

    public static boolean A(TL_stars.StarGift starGift) {
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            if (tL_starGiftUnique.onchain_sale || tL_starGiftUnique.fixed_sale) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void a(v08 v08Var, String str, TL_stars.StarGiftAttribute starGiftAttribute) {
        if (starGiftAttribute == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String v1 = t4b.v1(starGiftAttribute.rarity, numArr);
        mtb mtbVar = v08Var.U1;
        String str2 = starGiftAttribute.name;
        if (TextUtils.isEmpty(v1)) {
            v1 = null;
        }
        mtbVar.f(str, str2, v1, null, numArr[0]);
    }

    public static void b(v08 v08Var, TL_stars.StarGift starGift) {
        a(v08Var, ii6.M0(2131750338, null), (TL_stars.starGiftAttributeModel) e7b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
        a(v08Var, ii6.M0(2131750331, null), (TL_stars.starGiftAttributePattern) e7b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
        a(v08Var, ii6.M0(2131750339, null), (TL_stars.starGiftAttributeBackdrop) e7b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
    }

    public static void c(v08 v08Var, long j, int i, ayb aybVar) {
        mtb mtbVar = v08Var.U1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            mtbVar.g(ii6.M0(2131749503, null), TextUtils.concat(l(r(i, j)), " ", l61.b(i(i), null, aybVar, null)), null, null);
        }
        mtbVar.g(ii6.M0(2131749460, null), l(j - r(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final ayb aybVar, final zmc zmcVar, final m41 m41Var, final Runnable runnable, final Runnable runnable2, final j49 j49Var, final m1b m1bVar) {
        long j2;
        TLRPC.InputPeer inputPeer;
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            final long e = glc.h(i).e();
            if (j != 0 && j != e) {
                j2 = j;
            } else {
                j2 = 0;
            }
            int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i2 != 0) {
                inputPeer = mj7.s1(i).j1(j2);
            } else {
                inputPeer = null;
            }
            if (i2 == 0 || inputPeer != null) {
                final c D = c.D(i);
                if (D.e != null) {
                    final long j3 = tL_starGiftUnique.getResellAmount(jk.b).b;
                    TLRPC.InputPeer inputPeer2 = inputPeer;
                    long A = D.A();
                    if (A < j3 && v75.c(i)) {
                        zmcVar.a(Boolean.TRUE);
                        f18 f18Var = new f18(zmcVar, A, j3, context, i, aybVar, tL_starGiftUnique, j, tL_textWithEntities, z, m41Var, runnable, runnable2, j49Var, m1bVar);
                        boolean z2 = o21.a;
                        hy4 hy4Var = new hy4(f18Var, (byte) 4);
                        TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                        tL_payments_getStarsRevenueStats.ton = true;
                        tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new tf(hy4Var, (byte) 29));
                        return;
                    } else if (v08.T0(context, i, aybVar, j3, 2131749542)) {
                        TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
                        buystargiftonchain.slug = tL_starGiftUnique.slug;
                        buystargiftonchain.expected_amount = j3;
                        buystargiftonchain.peer = inputPeer2;
                        buystargiftonchain.message = tL_textWithEntities;
                        buystargiftonchain.show_name = z;
                        final String j4 = j(tL_starGiftUnique);
                        final long j5 = j2;
                        final g18 g18Var = new g18(context, i, tL_starGiftUnique, j3, aybVar, zmcVar, m41Var, j, tL_textWithEntities, z, runnable, runnable2, j49Var, m1bVar);
                        s(context, i, buystargiftonchain, Boolean.valueOf(tL_starGiftUnique.fixed_sale), aybVar, zmcVar, m41Var, new smc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                int i3;
                                String str;
                                x85 x85Var = (x85) obj;
                                Boolean bool = (Boolean) obj2;
                                boolean booleanValue = bool.booleanValue();
                                long j6 = j3;
                                if (!booleanValue && x85Var.b != j6) {
                                    g18Var.run();
                                    return;
                                }
                                x85Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                                long j7 = x85Var.b;
                                final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                                x85Var.i = tL_starGiftUnique2;
                                Context context2 = context;
                                final int i4 = i;
                                ayb aybVar2 = aybVar;
                                v08 v08Var = new v08(context2, i4, tL_starGiftUnique2, aybVar2);
                                String M0 = ii6.M0(2131749590, null);
                                if (bool.booleanValue()) {
                                    i3 = 2131749591;
                                } else {
                                    i3 = 2131749592;
                                }
                                String a0 = ii6.a0(null, null, 2131749550, ik.j(j6, jk.b).d());
                                final String str2 = j4;
                                v08Var.b1(bm.V2(ii6.a0(null, null, i3, str2, a0)), M0);
                                String M02 = ii6.M0(2131749463, null);
                                SpannableStringBuilder o = w18.o(j6);
                                mtb mtbVar = v08Var.U1;
                                mtbVar.g(M02, o, null, null);
                                if (j7 > j6) {
                                    mtbVar.g(ii6.M0(2131749468, null), w18.l(j7 - j6), null, null);
                                }
                                final long j8 = j5;
                                if (j8 != 0) {
                                    mtbVar.g(ii6.M0(2131742573, null), si3.k(i4, j8), null, null);
                                    TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                                    if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                        bb7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                        str = null;
                                        mtbVar.g(ii6.M0(2131748321, null), ry3.m(spannableStringBuilder, null, false, null, 0), null, null);
                                    } else {
                                        str = null;
                                    }
                                } else {
                                    str = null;
                                    mtbVar.g(ii6.M0(2131749460, null), str2, null, null);
                                }
                                w18.b(v08Var, tL_starGiftUnique2);
                                v08Var.Y0(ii6.M0(2131749593, str));
                                v08Var.l2 = 2131749542;
                                v08Var.Z0(x85Var);
                                Runnable runnable3 = runnable;
                                final m1b m1bVar2 = m1bVar;
                                bf bfVar = new bf(runnable3, tL_starGiftUnique2, j8, str2, i4, m1bVar2);
                                final j49 j49Var2 = j49Var;
                                final Runnable runnable4 = runnable2;
                                final long j9 = e;
                                v08Var.X0(bfVar, new zmc() {
                                    @Override
                                    public final void a(Object obj3) {
                                        boolean booleanValue2 = ((Boolean) obj3).booleanValue();
                                        TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                        String str3 = str2;
                                        m1b m1bVar3 = m1bVar2;
                                        if (!booleanValue2) {
                                            j49 j49Var3 = j49.this;
                                            if (j49Var3 != null) {
                                                j49Var3.run();
                                            }
                                            w18.x(tL_starGiftUnique3, ii6.a0(null, null, 2131749551, str3), m1bVar3);
                                            return;
                                        }
                                        runnable4.run();
                                        int i5 = i4;
                                        e7b.v(i5, false).O(tL_starGiftUnique3.slug);
                                        long j10 = j8;
                                        if (j10 != 0) {
                                            e7b.v(i5, false).M(j10);
                                            w18.x(tL_starGiftUnique3, ii6.a0(null, null, 2131749594, str3, si3.r(i5, j10)), m1bVar3);
                                            return;
                                        }
                                        e7b.v(i5, false).M(j9);
                                        c D2 = c.D(i5);
                                        String str4 = tL_starGiftUnique3.gift_address;
                                        w75 w75Var = D2.C;
                                        bm.r(w75Var);
                                        D2.z = str4;
                                        D2.A = null;
                                        D2.B = 0;
                                        D2.B().d();
                                        D2.H().h();
                                        D2.M();
                                        int i6 = D2.B;
                                        long[] jArr = c.V;
                                        if (i6 < 7) {
                                            D2.B = i6 + 1;
                                            bm.g3(w75Var, jArr[i6]);
                                        }
                                        w18.x(tL_starGiftUnique3, ii6.a0(null, null, 2131749595, str3), m1bVar3);
                                    }
                                }, new j18(context2, i4, aybVar2, v08Var, bool, (byte) 0));
                                v08Var.show();
                            }
                        }, new d32(g18Var, (byte) 6));
                        return;
                    } else {
                        return;
                    }
                }
                zmcVar.a(Boolean.TRUE);
                Runnable runnable3 = new Runnable() {
                    @Override
                    public final void run() {
                        Boolean bool = Boolean.FALSE;
                        zmc zmcVar2 = zmc.this;
                        zmcVar2.a(bool);
                        TL_wallet.WalletState walletState = D.e;
                        m41 m41Var2 = m41Var;
                        if (walletState != null) {
                            w18.d(context, i, tL_starGiftUnique, j, tL_textWithEntities, z, aybVar, zmcVar2, m41Var2, runnable, runnable2, j49Var, m1bVar);
                        } else if (m41Var2 != null) {
                            m41Var2.Z(null).j();
                        }
                    }
                };
                if (D.e != null) {
                    runnable3.run();
                    return;
                }
                D.w.add(runnable3);
                if (D.D == -1) {
                    D.l0();
                }
            }
        }
    }

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final ayb aybVar, final o1b o1bVar, final m41 m41Var, final p1b p1bVar, final q1b q1bVar) {
        int i2;
        final long j2;
        final TLRPC.InputPeer inputPeer;
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && j >= 0) {
            final long e = glc.h(i).e();
            if (i2 != 0 && j != e) {
                j2 = j;
            } else {
                j2 = 0;
            }
            int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i3 != 0) {
                inputPeer = mj7.s1(i).j1(j2);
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
                        u(context, aybVar, ii6.M0(2131749356, null), null);
                        return;
                    }
                }
                final long a2 = tL_starGiftUnique.getResellAmount(jk.a).a();
                final String j3 = j(tL_starGiftUnique);
                t(i, tL_starGiftUnique, inputPeer, tL_textWithEntities, z, 0L, o1bVar, new smc() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String str2;
                        String str3;
                        ?? r10;
                        String a0;
                        char c2;
                        String str4;
                        x85 x85Var = (x85) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final Context context2 = context;
                        final int i4 = i;
                        final ayb aybVar2 = aybVar;
                        m41 m41Var2 = m41Var;
                        final long j4 = j2;
                        if (x85Var == null) {
                            w18.y(context2, i4, aybVar2, m41Var2, tL_error, j4);
                        } else if (!v08.T0(context2, i4, aybVar2, x85Var.b, 2131749542)) {
                        } else {
                            long j5 = x85Var.b;
                            final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            final v08 v08Var = new v08(context2, i4, tL_starGiftUnique2, aybVar2);
                            long j6 = a2;
                            String H = ii6.H(',', "Stars", (int) j6);
                            String a02 = ii6.a0(null, null, 2131749550, ik.j(j5, jk.b).d());
                            String M0 = ii6.M0(2131749360, null);
                            int i5 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                            String str5 = j3;
                            if (i5 != 0) {
                                Object[] objArr = {str5, H, a02, si3.r(i4, j4)};
                                str2 = a02;
                                str3 = H;
                                r10 = 0;
                                a0 = ii6.a0(null, null, 2131749361, objArr);
                            } else {
                                str2 = a02;
                                str3 = H;
                                r10 = 0;
                                a0 = ii6.a0(null, null, 2131749362, str5, str3, str2);
                            }
                            v08Var.b1(bm.V2(a0), M0);
                            String M02 = ii6.M0(2131749463, r10);
                            SpannableStringBuilder c1 = k9b.c1(false, "⭐️ ".concat(ii6.E(j6, ',')), 0.8f, r10);
                            mtb mtbVar = v08Var.U1;
                            mtbVar.g(M02, c1, r10, r10);
                            mtbVar.g(ii6.M0(2131749349, r10), w18.o(j5), r10, r10);
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (i5 != 0) {
                                mtbVar.g(ii6.M0(2131742573, r10), si3.k(i4, j4), r10, r10);
                                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                    bb7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                    str4 = null;
                                    c2 = 0;
                                    mtbVar.g(ii6.M0(2131748321, null), ry3.m(spannableStringBuilder, null, false, null, 0), null, null);
                                } else {
                                    str4 = null;
                                    c2 = 0;
                                }
                            } else {
                                ?? r12 = r10;
                                c2 = 0;
                                mtbVar.g(ii6.M0(2131749460, r12), str5, r12, r12);
                                str4 = r12;
                            }
                            w18.b(v08Var, tL_starGiftUnique2);
                            Object[] objArr2 = new Object[1];
                            objArr2[c2] = str3;
                            v08Var.a1(ii6.a0(str4, str4, 2131749352, objArr2));
                            Object[] objArr3 = new Object[1];
                            objArr3[c2] = str2;
                            v08Var.Y0(ii6.a0(str4, str4, 2131749350, objArr3));
                            v08Var.l2 = 2131749542;
                            v08Var.Z0(x85Var);
                            TLRPC.InputPeer inputPeer2 = inputPeer;
                            boolean z2 = z;
                            long j7 = j;
                            o1b o1bVar2 = o1bVar;
                            p1b p1bVar2 = p1bVar;
                            q1b q1bVar2 = q1bVar;
                            v08Var.s2 = new q18(i4, tL_starGiftUnique2, inputPeer2, tL_textWithEntities2, z2, j5, v08Var, context2, j7, aybVar2, o1bVar2, m41Var2, p1bVar2, q1bVar2, j4);
                            final long j8 = e;
                            v08Var.X0(new le2(i4, tL_starGiftUnique2, j4, j8, p1bVar2, str5, (byte) 6), new kr2(i4, tL_starGiftUnique2, str5, q1bVar2), new zmc() {
                                @Override
                                public final void a(Object obj3) {
                                    long j9;
                                    String str6 = (String) obj3;
                                    boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                    int i6 = i4;
                                    long j10 = j4;
                                    if (equals) {
                                        TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                        w18.q(i6, tL_starGiftUnique3.slug, true);
                                        String str7 = tL_starGiftUnique3.slug;
                                        if (j10 != 0) {
                                            j9 = j10;
                                        } else {
                                            j9 = j8;
                                        }
                                        sv7 f = sv7.f(i6);
                                        o18 o18Var = new o18(r0, f);
                                        r18 r18Var = new r18(str7, i6, j9, o18Var);
                                        ov7[] ov7VarArr = {r18Var};
                                        f.a(r18Var, 1);
                                        bm.g3(o18Var, 600000L);
                                    }
                                    w18.y(context2, i6, aybVar2, v08Var.j(), str6, j10);
                                }
                            });
                            v08Var.show();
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
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && !tL_starGiftUnique.resale_ton_only && !p(tL_starGiftUnique) && !tL_starGiftUnique.onchain_sale && !tL_starGiftUnique.fixed_sale && j >= 0) {
            gs gsVar = mj7.s1(i).n4;
            if (gsVar.x.f && gsVar.w0.f && tL_starGiftUnique.getResellAmount(jk.a).a() > 0) {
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
        return e37.m(starGift.num, ',', sb);
    }

    public static String k(long j) {
        return ii6.a0(null, null, 2131749550, ik.j(j, jk.b).d());
    }

    public static SpannableStringBuilder l(long j) {
        return k9b.c1(true, "⭐️ ".concat(ik.j(j, jk.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder m(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String n(long j) {
        return ii6.a0(null, null, 2131749550, c.s(j, false));
    }

    public static SpannableStringBuilder o(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        String z = z(j);
        if (z != null) {
            spannableStringBuilder.append((CharSequence) " (~").append((CharSequence) z).append((CharSequence) ")");
        }
        return spannableStringBuilder;
    }

    public static boolean p(TL_stars.StarGift starGift) {
        ArrayList<TL_stars.StarsAmount> arrayList;
        if (A(starGift) && (arrayList = starGift.resell_amount) != null && !arrayList.isEmpty()) {
            return true;
        }
        return false;
    }

    public static void q(int i, String str, boolean z) {
        HashMap hashMap = a;
        if (z) {
            hashMap.put(i + "_" + str, Long.valueOf(SystemClock.elapsedRealtime()));
            return;
        }
        hashMap.remove(i + "_" + str);
    }

    public static long r(int i, long j) {
        if (j <= 0 || i <= 0) {
            return 0L;
        }
        long j2 = i;
        return (((j % 10000) * j2) / 10000) + ((j / 10000) * j2);
    }

    public static void s(final Context context, final int i, TLMethod tLMethod, final Boolean bool, final ayb aybVar, final zmc zmcVar, final m41 m41Var, final smc smcVar, final d32 d32Var) {
        zmcVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new tc((byte) 0), new smc() {
            @Override
            public final void a(Object obj, Object obj2) {
                String str;
                TL_stars.StarGiftOnchainSalePayload starGiftOnchainSalePayload = (TL_stars.StarGiftOnchainSalePayload) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                zmc.this.a(Boolean.FALSE);
                boolean z = starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainFixedSalePayload;
                Context context2 = context;
                int i2 = i;
                ayb aybVar2 = aybVar;
                m41 m41Var2 = m41Var;
                x85 x85Var = null;
                try {
                    if (z) {
                        TL_stars.TL_payments_starGiftOnchainFixedSalePayload tL_payments_starGiftOnchainFixedSalePayload = (TL_stars.TL_payments_starGiftOnchainFixedSalePayload) starGiftOnchainSalePayload;
                        ArrayList<TL_stars.TL_payments_starGiftOnchainOfferTxMessage> arrayList = tL_payments_starGiftOnchainFixedSalePayload.messages;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            x85 a2 = x85.a(tL_payments_starGiftOnchainFixedSalePayload.messages);
                            ArrayList<TL_stars.TL_payments_starGiftOnchainOfferTxMessage> arrayList2 = tL_payments_starGiftOnchainFixedSalePayload.gasless_messages;
                            if (arrayList2 != null && !arrayList2.isEmpty()) {
                                x85 a3 = x85.a(tL_payments_starGiftOnchainFixedSalePayload.gasless_messages);
                                List list = a3.g;
                                if (list == null) {
                                    list = Collections.singletonList(a3);
                                }
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((x85) it.next()).e != 3) {
                                            break;
                                        }
                                    } else {
                                        x85Var = a3;
                                        break;
                                    }
                                }
                                a2.f = x85Var;
                            }
                            x85Var = a2;
                        }
                    } else if (starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainSalePayload) {
                        TL_stars.TL_payments_starGiftOnchainSalePayload tL_payments_starGiftOnchainSalePayload = (TL_stars.TL_payments_starGiftOnchainSalePayload) starGiftOnchainSalePayload;
                        if (!TextUtils.isEmpty(tL_payments_starGiftOnchainSalePayload.nft_address)) {
                            x85Var = new x85(tL_payments_starGiftOnchainSalePayload.nft_address, tL_payments_starGiftOnchainSalePayload.amount, tL_payments_starGiftOnchainSalePayload.payload, null, 3);
                        }
                    }
                    if (x85Var == null) {
                        d32 d32Var2 = d32Var;
                        if (d32Var2 != null && tL_error != null && (str = tL_error.text) != null && ((Boolean) d32Var2.a(str)).booleanValue()) {
                            return;
                        }
                        w18.w(context2, i2, aybVar2, m41Var2, tL_error, bool);
                        return;
                    }
                    List<x85> list2 = x85Var.g;
                    if (list2 == null) {
                        list2 = Collections.singletonList(x85Var);
                    }
                    for (x85 x85Var2 : list2) {
                        if (x85Var2.e != 3) {
                            w18.v(context2, i2, aybVar2, m41Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                            return;
                        }
                    }
                    smcVar.a(x85Var, Boolean.valueOf(z));
                } catch (Exception e) {
                    cg4.g(e, true);
                    w18.v(context2, i2, aybVar2, m41Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                }
            }
        });
    }

    public static void t(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, o1b o1bVar, smc smcVar) {
        TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
        buystargiftonchain.slug = tL_starGiftUnique.slug;
        buystargiftonchain.expected_amount = j;
        buystargiftonchain.peer = inputPeer;
        buystargiftonchain.message = tL_textWithEntities;
        buystargiftonchain.show_name = z;
        if (o1bVar != null) {
            o1bVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(buystargiftonchain, new tc((byte) 0), new p(o1bVar, smcVar, tL_starGiftUnique, (byte) 24), 2);
    }

    public static void u(Context context, ayb aybVar, String str, Boolean bool) {
        int i;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
        if (bool == null) {
            i = 2131689472;
        } else if (bool.booleanValue()) {
            i = 2131749557;
        } else {
            i = 2131749558;
        }
        String M0 = ii6.M0(i, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = str;
        o40.v(null, 2131747473, alertDialog$Builder, null);
    }

    public static void v(Context context, int i, ayb aybVar, m41 m41Var, String str, Boolean bool) {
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
                M0 = ii6.M0(2131749526, null);
                break;
            case 1:
                M0 = ii6.M0(2131749528, null);
                break;
            case 2:
            case 23:
                M0 = ii6.M0(f(bool, 2131749579, 2131749578, 2131749578), null);
                break;
            case 3:
                M0 = ii6.M0(f(bool, 2131749568, 2131749567, 2131749567), null);
                break;
            case 4:
                gs gsVar = mj7.s1(i).n4;
                long f = gsVar.q.f();
                long f2 = gsVar.r.f();
                if (f > 0 && f2 > f) {
                    M0 = ii6.a0(null, null, 2131749569, n(f), n(f2));
                } else {
                    M0 = ii6.M0(2131749570, null);
                }
                z = false;
                break;
            case 5:
                M0 = ii6.M0(f(bool, 2131749564, 2131749563, 2131749563), null);
                break;
            case 6:
            case '\f':
                M0 = ii6.M0(2131742676, null);
                break;
            case 7:
                M0 = ii6.M0(f(bool, 2131749566, 2131749565, 2131749565), null);
                z = false;
                break;
            case '\b':
                M0 = ii6.M0(2131749559, null);
                z = false;
                break;
            case '\t':
                M0 = ii6.M0(2131749554, null);
                break;
            case '\n':
            case '\r':
                M0 = ii6.M0(2131749560, null);
                z = false;
                break;
            case 11:
                M0 = ii6.M0(2131749556, null);
                break;
            case 14:
                M0 = ii6.M0(f(bool, 2131749581, 2131749580, 2131749580), null);
                z = false;
                break;
            case 15:
                M0 = ii6.M0(2131749555, null);
                z = false;
                break;
            case 16:
                M0 = ii6.M0(f(bool, 2131749575, 2131749574, 2131749575), null);
                z = false;
                break;
            case 17:
            case 22:
                return;
            case 18:
                M0 = ii6.M0(f(bool, 2131749577, 2131749576, 2131749576), null);
                z = false;
                break;
            case 19:
                M0 = ii6.M0(2131749573, null);
                break;
            case 20:
                M0 = ii6.M0(f(bool, 2131749562, 2131749561, 2131749561), null);
                z = false;
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
                String M02 = ii6.M0(2131749437, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M02;
                deVar.U = ii6.M0(f(bool, 2131749553, 2131749552, 2131749552), null);
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                alertDialog$Builder.j(ii6.M0(2131749472, null), new qs7((byte) 8));
                alertDialog$Builder.o();
                return;
            case 24:
                M0 = ii6.M0(f(bool, 2131749572, 2131749571, 2131749571), null);
                z = false;
                break;
            default:
                if (m41Var != null) {
                    m41Var.f0(str, false);
                    return;
                } else {
                    m41.c0(str);
                    return;
                }
        }
        if (z && m41Var != null) {
            m41Var.t(M0, aybVar).j();
        } else {
            u(context, aybVar, M0, bool);
        }
    }

    public static void w(Context context, int i, ayb aybVar, m41 m41Var, TLRPC.TL_error tL_error, Boolean bool) {
        v(context, i, aybVar, m41Var, (tL_error == null || (r10 = tL_error.text) == null) ? "NULL_ERROR" : "NULL_ERROR", bool);
    }

    public static void x(TL_stars.StarGift starGift, String str, m1b m1bVar) {
        bm.f3(new gj7(m1bVar, starGift, str, (byte) 24));
    }

    public static void y(android.content.Context r8, int r9, defpackage.ayb r10, defpackage.m41 r11, java.lang.Object r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w18.y(android.content.Context, int, ayb, m41, java.lang.Object, long):void");
    }

    public static String z(long j) {
        double f = ik.j(j, jk.b).f();
        if (f <= 0.0d) {
            return null;
        }
        mj0.h();
        return mj0.f("USD", 2, (long) (f * 100.0d), false);
    }
}
