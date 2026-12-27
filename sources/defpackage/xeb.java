package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
public final class xeb implements Runnable {
    public final byte a;
    public final sgb b;
    public final TLObject c;

    public xeb(sgb sgbVar, TLObject tLObject, byte b) {
        this.a = b;
        this.b = sgbVar;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        TLObject tLObject = this.c;
        final sgb sgbVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList3.get(i);
                        i++;
                        if (obj instanceof TL_stars.TL_starsGiveawayOption) {
                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) obj;
                            arrayList.add(tL_starsGiveawayOption);
                            if (tL_starsGiveawayOption.store_product != null && !a41.b()) {
                                arrayList2.add(tL_starsGiveawayOption);
                                tL_starsGiveawayOption.loadingStorePrice = true;
                            }
                        }
                    }
                    sgbVar.o = true;
                }
                sgbVar.p = arrayList;
                sgbVar.n = false;
                e38.f(sgbVar.a).k(227, new Object[0]);
                if (!arrayList2.isEmpty()) {
                    Runnable runnable = new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            final ArrayList arrayList4 = arrayList2;
                            final sgb sgbVar2 = sgbVar;
                            int i2 = 0;
                            switch (b2) {
                                case 0:
                                    ArrayList arrayList5 = new ArrayList();
                                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                                        r53 r53Var = new r53();
                                        r53Var.c = "inapp";
                                        r53Var.b = ((TL_stars.TL_starsGiveawayOption) arrayList4.get(i3)).store_product;
                                        arrayList5.add(r53Var.a());
                                    }
                                    vk0.h().o(arrayList5, new uk0() {
                                        @Override
                                        public final void b(final yk0 yk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final sgb sgbVar3 = sgbVar2;
                                                    final ArrayList arrayList6 = arrayList4;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList7 = arrayList6;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar4 = sgbVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = yk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            w59 w59Var = (w59) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList7.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList7.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption = (TL_stars.TL_starsGiftOption) arrayList7.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption.currency = a.c;
                                                                                tL_starsGiftOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar4.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar4.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) sgbVar4.m.get(i7);
                                                                            if (tL_starsGiftOption2 != null && tL_starsGiftOption2.loadingStorePrice) {
                                                                                tL_starsGiftOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar4.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList7.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList7.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList7.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar4.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar4.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar4.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar4.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList7.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList7.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption = (TL_stars.TL_starsTopupOption) arrayList7.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar4.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar4.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) sgbVar4.j.get(i15);
                                                                            if (tL_starsTopupOption2 != null && tL_starsTopupOption2.loadingStorePrice) {
                                                                                tL_starsTopupOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar4.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final sgb sgbVar4 = sgbVar2;
                                                    final ArrayList arrayList7 = arrayList4;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList7;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = yk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            w59 w59Var = (w59) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList72.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList72.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption = (TL_stars.TL_starsGiftOption) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption.currency = a.c;
                                                                                tL_starsGiftOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption2 != null && tL_starsGiftOption2.loadingStorePrice) {
                                                                                tL_starsGiftOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList72.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList72.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList72.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList72.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption = (TL_stars.TL_starsTopupOption) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption2 != null && tL_starsTopupOption2.loadingStorePrice) {
                                                                                tL_starsTopupOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final sgb sgbVar5 = sgbVar2;
                                                    final ArrayList arrayList8 = arrayList4;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList8;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = yk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            w59 w59Var = (w59) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList72.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList72.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption = (TL_stars.TL_starsGiftOption) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption.currency = a.c;
                                                                                tL_starsGiftOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption2 != null && tL_starsGiftOption2.loadingStorePrice) {
                                                                                tL_starsGiftOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList72.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList72.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList72.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList72.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption = (TL_stars.TL_starsTopupOption) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption2 != null && tL_starsTopupOption2.loadingStorePrice) {
                                                                                tL_starsTopupOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                case 1:
                                    ArrayList arrayList6 = new ArrayList();
                                    while (i2 < arrayList4.size()) {
                                        r53 r53Var2 = new r53();
                                        r53Var2.c = "inapp";
                                        r53Var2.b = ((TL_stars.TL_starsTopupOption) arrayList4.get(i2)).store_product;
                                        arrayList6.add(r53Var2.a());
                                        i2++;
                                    }
                                    vk0.h().o(arrayList6, new uk0() {
                                        @Override
                                        public final void b(final yk0 yk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final sgb sgbVar3 = sgbVar2;
                                                    final ArrayList arrayList62 = arrayList4;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList62;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = yk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            w59 w59Var = (w59) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList72.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList72.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption = (TL_stars.TL_starsGiftOption) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption.currency = a.c;
                                                                                tL_starsGiftOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption2 != null && tL_starsGiftOption2.loadingStorePrice) {
                                                                                tL_starsGiftOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList72.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList72.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList72.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList72.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption = (TL_stars.TL_starsTopupOption) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption2 != null && tL_starsTopupOption2.loadingStorePrice) {
                                                                                tL_starsTopupOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final sgb sgbVar4 = sgbVar2;
                                                    final ArrayList arrayList7 = arrayList4;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList7;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = yk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            w59 w59Var = (w59) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList72.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList72.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption = (TL_stars.TL_starsGiftOption) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption.currency = a.c;
                                                                                tL_starsGiftOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption2 != null && tL_starsGiftOption2.loadingStorePrice) {
                                                                                tL_starsGiftOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList72.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList72.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList72.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList72.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption = (TL_stars.TL_starsTopupOption) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption2 != null && tL_starsTopupOption2.loadingStorePrice) {
                                                                                tL_starsTopupOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final sgb sgbVar5 = sgbVar2;
                                                    final ArrayList arrayList8 = arrayList4;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList8;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = yk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            w59 w59Var = (w59) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList72.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList72.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption = (TL_stars.TL_starsGiftOption) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption.currency = a.c;
                                                                                tL_starsGiftOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption2 != null && tL_starsGiftOption2.loadingStorePrice) {
                                                                                tL_starsGiftOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList72.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList72.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList72.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList72.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption = (TL_stars.TL_starsTopupOption) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption2 != null && tL_starsTopupOption2.loadingStorePrice) {
                                                                                tL_starsTopupOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    ArrayList arrayList7 = new ArrayList();
                                    while (i2 < arrayList4.size()) {
                                        r53 r53Var3 = new r53();
                                        r53Var3.c = "inapp";
                                        r53Var3.b = ((TL_stars.TL_starsGiftOption) arrayList4.get(i2)).store_product;
                                        arrayList7.add(r53Var3.a());
                                        i2++;
                                    }
                                    vk0.h().o(arrayList7, new uk0() {
                                        @Override
                                        public final void b(final yk0 yk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final sgb sgbVar3 = sgbVar2;
                                                    final ArrayList arrayList62 = arrayList4;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList62;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = yk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            w59 w59Var = (w59) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList72.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList72.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption = (TL_stars.TL_starsGiftOption) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption.currency = a.c;
                                                                                tL_starsGiftOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption2 != null && tL_starsGiftOption2.loadingStorePrice) {
                                                                                tL_starsGiftOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList72.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList72.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList72.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList72.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption = (TL_stars.TL_starsTopupOption) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption2 != null && tL_starsTopupOption2.loadingStorePrice) {
                                                                                tL_starsTopupOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final sgb sgbVar4 = sgbVar2;
                                                    final ArrayList arrayList72 = arrayList4;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = yk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            w59 w59Var = (w59) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList722.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption = (TL_stars.TL_starsGiftOption) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption.currency = a.c;
                                                                                tL_starsGiftOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption2 != null && tL_starsGiftOption2.loadingStorePrice) {
                                                                                tL_starsGiftOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList722.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList722.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption = (TL_stars.TL_starsTopupOption) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption2 != null && tL_starsTopupOption2.loadingStorePrice) {
                                                                                tL_starsTopupOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final sgb sgbVar5 = sgbVar2;
                                                    final ArrayList arrayList8 = arrayList4;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = yk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            w59 w59Var = (w59) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList722.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption = (TL_stars.TL_starsGiftOption) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption.currency = a.c;
                                                                                tL_starsGiftOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption2 != null && tL_starsGiftOption2.loadingStorePrice) {
                                                                                tL_starsGiftOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList722.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList722.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption = (TL_stars.TL_starsTopupOption) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption2 != null && tL_starsTopupOption2.loadingStorePrice) {
                                                                                tL_starsTopupOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    };
                    if (!vk0.h().j()) {
                        vk0.h().i.add(runnable);
                        return;
                    } else {
                        runnable.run();
                        return;
                    }
                }
                return;
            case 1:
                int i2 = sgbVar.a;
                sgbVar.x = false;
                if (tLObject instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject;
                    kq7.w1(i2).q4(starsStatus.users, false);
                    kq7.w1(i2).j4(starsStatus.chats, false);
                    sgbVar.v.addAll(starsStatus.subscriptions);
                    if ((starsStatus.flags & 4) != 0) {
                        z = false;
                    }
                    sgbVar.y = z;
                    sgbVar.w = starsStatus.subscriptions_next_offset;
                    sgbVar.j0(starsStatus.balance);
                    e38.f(i2).k(230, new Object[0]);
                    return;
                }
                return;
            case 2:
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList6 = ((Vector) tLObject).objects;
                    int size2 = arrayList6.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj2 = arrayList6.get(i3);
                        i3++;
                        if (obj2 instanceof TL_stars.TL_starsTopupOption) {
                            TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) obj2;
                            arrayList4.add(tL_starsTopupOption);
                            if (tL_starsTopupOption.store_product != null && !a41.b()) {
                                arrayList5.add(tL_starsTopupOption);
                                tL_starsTopupOption.loadingStorePrice = true;
                            }
                        }
                    }
                    sgbVar.i = true;
                }
                sgbVar.j = arrayList4;
                sgbVar.h = false;
                e38.f(sgbVar.a).k(225, new Object[0]);
                if (!arrayList5.isEmpty()) {
                    Runnable runnable2 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            final ArrayList arrayList42 = arrayList5;
                            final sgb sgbVar2 = sgbVar;
                            int i22 = 0;
                            switch (b2) {
                                case 0:
                                    ArrayList arrayList52 = new ArrayList();
                                    for (int i32 = 0; i32 < arrayList42.size(); i32++) {
                                        r53 r53Var = new r53();
                                        r53Var.c = "inapp";
                                        r53Var.b = ((TL_stars.TL_starsGiveawayOption) arrayList42.get(i32)).store_product;
                                        arrayList52.add(r53Var.a());
                                    }
                                    vk0.h().o(arrayList52, new uk0() {
                                        @Override
                                        public final void b(final yk0 yk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final sgb sgbVar3 = sgbVar2;
                                                    final ArrayList arrayList62 = arrayList42;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList62;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = yk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            w59 w59Var = (w59) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList722.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption = (TL_stars.TL_starsGiftOption) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption.currency = a.c;
                                                                                tL_starsGiftOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption2 != null && tL_starsGiftOption2.loadingStorePrice) {
                                                                                tL_starsGiftOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList722.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList722.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption2 != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption2.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption2.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption22 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption22 != null && tL_starsTopupOption22.loadingStorePrice) {
                                                                                tL_starsTopupOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final sgb sgbVar4 = sgbVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = yk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            w59 w59Var = (w59) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList722.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption = (TL_stars.TL_starsGiftOption) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption.currency = a.c;
                                                                                tL_starsGiftOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption2 != null && tL_starsGiftOption2.loadingStorePrice) {
                                                                                tL_starsGiftOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList722.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList722.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption2 != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption2.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption2.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption22 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption22 != null && tL_starsTopupOption22.loadingStorePrice) {
                                                                                tL_starsTopupOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final sgb sgbVar5 = sgbVar2;
                                                    final ArrayList arrayList8 = arrayList42;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = yk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            w59 w59Var = (w59) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList722.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption = (TL_stars.TL_starsGiftOption) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption.currency = a.c;
                                                                                tL_starsGiftOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption2 != null && tL_starsGiftOption2.loadingStorePrice) {
                                                                                tL_starsGiftOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList722.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList722.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption2 != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption2.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption2.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption22 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption22 != null && tL_starsTopupOption22.loadingStorePrice) {
                                                                                tL_starsTopupOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                case 1:
                                    ArrayList arrayList62 = new ArrayList();
                                    while (i22 < arrayList42.size()) {
                                        r53 r53Var2 = new r53();
                                        r53Var2.c = "inapp";
                                        r53Var2.b = ((TL_stars.TL_starsTopupOption) arrayList42.get(i22)).store_product;
                                        arrayList62.add(r53Var2.a());
                                        i22++;
                                    }
                                    vk0.h().o(arrayList62, new uk0() {
                                        @Override
                                        public final void b(final yk0 yk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final sgb sgbVar3 = sgbVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = yk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            w59 w59Var = (w59) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList722.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption = (TL_stars.TL_starsGiftOption) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption.currency = a.c;
                                                                                tL_starsGiftOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption2 != null && tL_starsGiftOption2.loadingStorePrice) {
                                                                                tL_starsGiftOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList722.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList722.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption2 != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption2.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption2.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption22 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption22 != null && tL_starsTopupOption22.loadingStorePrice) {
                                                                                tL_starsTopupOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final sgb sgbVar4 = sgbVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = yk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            w59 w59Var = (w59) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList722.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption = (TL_stars.TL_starsGiftOption) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption.currency = a.c;
                                                                                tL_starsGiftOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption2 != null && tL_starsGiftOption2.loadingStorePrice) {
                                                                                tL_starsGiftOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList722.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList722.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption2 != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption2.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption2.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption22 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption22 != null && tL_starsTopupOption22.loadingStorePrice) {
                                                                                tL_starsTopupOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final sgb sgbVar5 = sgbVar2;
                                                    final ArrayList arrayList8 = arrayList42;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = yk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            w59 w59Var = (w59) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList722.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption = (TL_stars.TL_starsGiftOption) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption.currency = a.c;
                                                                                tL_starsGiftOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption2 != null && tL_starsGiftOption2.loadingStorePrice) {
                                                                                tL_starsGiftOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList722.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList722.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption2 != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption2.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption2.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption22 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption22 != null && tL_starsTopupOption22.loadingStorePrice) {
                                                                                tL_starsTopupOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    ArrayList arrayList7 = new ArrayList();
                                    while (i22 < arrayList42.size()) {
                                        r53 r53Var3 = new r53();
                                        r53Var3.c = "inapp";
                                        r53Var3.b = ((TL_stars.TL_starsGiftOption) arrayList42.get(i22)).store_product;
                                        arrayList7.add(r53Var3.a());
                                        i22++;
                                    }
                                    vk0.h().o(arrayList7, new uk0() {
                                        @Override
                                        public final void b(final yk0 yk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final sgb sgbVar3 = sgbVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = yk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            w59 w59Var = (w59) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList722.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption = (TL_stars.TL_starsGiftOption) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption.currency = a.c;
                                                                                tL_starsGiftOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption2 != null && tL_starsGiftOption2.loadingStorePrice) {
                                                                                tL_starsGiftOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList722.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList722.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption2 != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption2.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption2.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption22 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption22 != null && tL_starsTopupOption22.loadingStorePrice) {
                                                                                tL_starsTopupOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final sgb sgbVar4 = sgbVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = yk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            w59 w59Var = (w59) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList722.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption = (TL_stars.TL_starsGiftOption) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption.currency = a.c;
                                                                                tL_starsGiftOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption2 != null && tL_starsGiftOption2.loadingStorePrice) {
                                                                                tL_starsGiftOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList722.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList722.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption2 != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption2.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption2.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption22 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption22 != null && tL_starsTopupOption22.loadingStorePrice) {
                                                                                tL_starsTopupOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final sgb sgbVar5 = sgbVar2;
                                                    final ArrayList arrayList8 = arrayList42;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i4 = yk0Var2.a;
                                                                    if (i4 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i4)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                            w59 w59Var = (w59) list2.get(i5);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList722.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption = (TL_stars.TL_starsGiftOption) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption.currency = a.c;
                                                                                tL_starsGiftOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption2 != null && tL_starsGiftOption2.loadingStorePrice) {
                                                                                tL_starsGiftOption2.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList722.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList722.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption2 != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption2.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption2.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption22 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption22 != null && tL_starsTopupOption22.loadingStorePrice) {
                                                                                tL_starsTopupOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    };
                    if (!vk0.h().j()) {
                        vk0.h().i.add(runnable2);
                        return;
                    } else {
                        runnable2.run();
                        return;
                    }
                }
                return;
            case 3:
                int i4 = sgbVar.a;
                sgbVar.A = false;
                if (tLObject instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject;
                    kq7.w1(i4).q4(starsStatus2.users, false);
                    kq7.w1(i4).j4(starsStatus2.chats, false);
                    sgbVar.z.addAll(starsStatus2.subscriptions);
                    sgbVar.j0(starsStatus2.balance);
                    e38.f(i4).k(230, new Object[0]);
                    return;
                }
                return;
            case 4:
                ArrayList arrayList7 = new ArrayList();
                final ArrayList arrayList8 = new ArrayList();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList9 = ((Vector) tLObject).objects;
                    int size3 = arrayList9.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList9.get(i5);
                        i5++;
                        if (obj3 instanceof TL_stars.TL_starsGiftOption) {
                            TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) obj3;
                            arrayList7.add(tL_starsGiftOption);
                            if (tL_starsGiftOption.store_product != null && !a41.b()) {
                                arrayList8.add(tL_starsGiftOption);
                                tL_starsGiftOption.loadingStorePrice = true;
                            }
                        }
                    }
                    sgbVar.l = true;
                }
                sgbVar.m = arrayList7;
                sgbVar.k = false;
                e38.f(sgbVar.a).k(226, new Object[0]);
                if (!arrayList8.isEmpty()) {
                    Runnable runnable3 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            final ArrayList arrayList42 = arrayList8;
                            final sgb sgbVar2 = sgbVar;
                            int i22 = 0;
                            switch (b2) {
                                case 0:
                                    ArrayList arrayList52 = new ArrayList();
                                    for (int i32 = 0; i32 < arrayList42.size(); i32++) {
                                        r53 r53Var = new r53();
                                        r53Var.c = "inapp";
                                        r53Var.b = ((TL_stars.TL_starsGiveawayOption) arrayList42.get(i32)).store_product;
                                        arrayList52.add(r53Var.a());
                                    }
                                    vk0.h().o(arrayList52, new uk0() {
                                        @Override
                                        public final void b(final yk0 yk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final sgb sgbVar3 = sgbVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = yk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            w59 w59Var = (w59) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList722.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption2 != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption2.currency = a.c;
                                                                                tL_starsGiftOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption2.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption22 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption22 != null && tL_starsGiftOption22.loadingStorePrice) {
                                                                                tL_starsGiftOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList722.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList722.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption2 != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption2.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption2.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption22 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption22 != null && tL_starsTopupOption22.loadingStorePrice) {
                                                                                tL_starsTopupOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final sgb sgbVar4 = sgbVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = yk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            w59 w59Var = (w59) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList722.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption2 != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption2.currency = a.c;
                                                                                tL_starsGiftOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption2.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption22 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption22 != null && tL_starsGiftOption22.loadingStorePrice) {
                                                                                tL_starsGiftOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList722.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList722.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption2 != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption2.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption2.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption22 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption22 != null && tL_starsTopupOption22.loadingStorePrice) {
                                                                                tL_starsTopupOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final sgb sgbVar5 = sgbVar2;
                                                    final ArrayList arrayList82 = arrayList42;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList82;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = yk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            w59 w59Var = (w59) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList722.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption2 != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption2.currency = a.c;
                                                                                tL_starsGiftOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption2.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption22 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption22 != null && tL_starsGiftOption22.loadingStorePrice) {
                                                                                tL_starsGiftOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList722.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList722.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption2 != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption2.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption2.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption22 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption22 != null && tL_starsTopupOption22.loadingStorePrice) {
                                                                                tL_starsTopupOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                case 1:
                                    ArrayList arrayList62 = new ArrayList();
                                    while (i22 < arrayList42.size()) {
                                        r53 r53Var2 = new r53();
                                        r53Var2.c = "inapp";
                                        r53Var2.b = ((TL_stars.TL_starsTopupOption) arrayList42.get(i22)).store_product;
                                        arrayList62.add(r53Var2.a());
                                        i22++;
                                    }
                                    vk0.h().o(arrayList62, new uk0() {
                                        @Override
                                        public final void b(final yk0 yk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final sgb sgbVar3 = sgbVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = yk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            w59 w59Var = (w59) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList722.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption2 != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption2.currency = a.c;
                                                                                tL_starsGiftOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption2.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption22 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption22 != null && tL_starsGiftOption22.loadingStorePrice) {
                                                                                tL_starsGiftOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList722.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList722.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption2 != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption2.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption2.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption22 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption22 != null && tL_starsTopupOption22.loadingStorePrice) {
                                                                                tL_starsTopupOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final sgb sgbVar4 = sgbVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = yk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            w59 w59Var = (w59) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList722.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption2 != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption2.currency = a.c;
                                                                                tL_starsGiftOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption2.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption22 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption22 != null && tL_starsGiftOption22.loadingStorePrice) {
                                                                                tL_starsGiftOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList722.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList722.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption2 != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption2.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption2.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption22 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption22 != null && tL_starsTopupOption22.loadingStorePrice) {
                                                                                tL_starsTopupOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final sgb sgbVar5 = sgbVar2;
                                                    final ArrayList arrayList82 = arrayList42;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList82;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = yk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            w59 w59Var = (w59) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList722.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption2 != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption2.currency = a.c;
                                                                                tL_starsGiftOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption2.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption22 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption22 != null && tL_starsGiftOption22.loadingStorePrice) {
                                                                                tL_starsGiftOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList722.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList722.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption2 != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption2.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption2.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption22 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption22 != null && tL_starsTopupOption22.loadingStorePrice) {
                                                                                tL_starsTopupOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    ArrayList arrayList72 = new ArrayList();
                                    while (i22 < arrayList42.size()) {
                                        r53 r53Var3 = new r53();
                                        r53Var3.c = "inapp";
                                        r53Var3.b = ((TL_stars.TL_starsGiftOption) arrayList42.get(i22)).store_product;
                                        arrayList72.add(r53Var3.a());
                                        i22++;
                                    }
                                    vk0.h().o(arrayList72, new uk0() {
                                        @Override
                                        public final void b(final yk0 yk0Var, final List list) {
                                            switch (r3) {
                                                case 0:
                                                    final sgb sgbVar3 = sgbVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar3;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = yk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            w59 w59Var = (w59) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList722.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption2 != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption2.currency = a.c;
                                                                                tL_starsGiftOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption2.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption22 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption22 != null && tL_starsGiftOption22.loadingStorePrice) {
                                                                                tL_starsGiftOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList722.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList722.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList722.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption2 != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption2.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption2.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption22 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption22 != null && tL_starsTopupOption22.loadingStorePrice) {
                                                                                tL_starsTopupOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                case 1:
                                                    final sgb sgbVar4 = sgbVar2;
                                                    final ArrayList arrayList722 = arrayList42;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList7222 = arrayList722;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar4;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = yk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            w59 w59Var = (w59) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList7222.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList7222.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) arrayList7222.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption2 != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption2.currency = a.c;
                                                                                tL_starsGiftOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption2.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption22 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption22 != null && tL_starsGiftOption22.loadingStorePrice) {
                                                                                tL_starsGiftOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList7222.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList7222.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList7222.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList7222.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList7222.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) arrayList7222.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption2 != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption2.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption2.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption22 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption22 != null && tL_starsTopupOption22.loadingStorePrice) {
                                                                                tL_starsTopupOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                default:
                                                    final sgb sgbVar5 = sgbVar2;
                                                    final ArrayList arrayList82 = arrayList42;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption2;
                                                            t59 a;
                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption2;
                                                            t59 a2;
                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption2;
                                                            double d;
                                                            t59 a3;
                                                            byte b3 = r5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList7222 = arrayList82;
                                                            List list2 = list;
                                                            yk0 yk0Var2 = yk0Var;
                                                            sgb sgbVar42 = sgbVar5;
                                                            switch (b3) {
                                                                case 0:
                                                                    int i42 = yk0Var2.a;
                                                                    if (i42 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i42)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                            w59 w59Var = (w59) list2.get(i52);
                                                                            int i6 = 0;
                                                                            while (true) {
                                                                                if (i6 < arrayList7222.size()) {
                                                                                    if (((TL_stars.TL_starsGiftOption) arrayList7222.get(i6)).store_product.equals(w59Var.c)) {
                                                                                        tL_starsGiftOption2 = (TL_stars.TL_starsGiftOption) arrayList7222.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiftOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiftOption2 != null && (a = w59Var.a()) != null) {
                                                                                tL_starsGiftOption2.currency = a.c;
                                                                                tL_starsGiftOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption2.currency)) * (a.b / 1000000.0d));
                                                                                tL_starsGiftOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.m != null) {
                                                                        for (int i7 = 0; i7 < sgbVar42.m.size(); i7++) {
                                                                            TL_stars.TL_starsGiftOption tL_starsGiftOption22 = (TL_stars.TL_starsGiftOption) sgbVar42.m.get(i7);
                                                                            if (tL_starsGiftOption22 != null && tL_starsGiftOption22.loadingStorePrice) {
                                                                                tL_starsGiftOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(226, new Object[0]);
                                                                    return;
                                                                case 1:
                                                                    int i8 = yk0Var2.a;
                                                                    if (i8 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i8)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                            w59 w59Var2 = (w59) list2.get(i9);
                                                                            int i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < arrayList7222.size()) {
                                                                                    if (((TL_stars.TL_starsGiveawayOption) arrayList7222.get(i10)).store_product.equals(w59Var2.c)) {
                                                                                        tL_starsGiveawayOption2 = (TL_stars.TL_starsGiveawayOption) arrayList7222.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsGiveawayOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsGiveawayOption2 != null && (a2 = w59Var2.a()) != null) {
                                                                                tL_starsGiveawayOption2.currency = a2.c;
                                                                                tL_starsGiveawayOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiveawayOption2.currency)) * (a2.b / 1000000.0d));
                                                                                tL_starsGiveawayOption2.loadingStorePrice = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (sgbVar42.p != null) {
                                                                        for (int i11 = 0; i11 < sgbVar42.p.size(); i11++) {
                                                                            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption3 = (TL_stars.TL_starsGiveawayOption) sgbVar42.p.get(i11);
                                                                            if (tL_starsGiveawayOption3 != null && tL_starsGiveawayOption3.loadingStorePrice) {
                                                                                tL_starsGiveawayOption3.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(227, new Object[0]);
                                                                    return;
                                                                default:
                                                                    int i12 = yk0Var2.a;
                                                                    if (i12 != 0) {
                                                                        sgb.c("BILLING_".concat(vk0.i(i12)));
                                                                        return;
                                                                    }
                                                                    if (list2 != null) {
                                                                        int i13 = 0;
                                                                        while (i13 < list2.size()) {
                                                                            w59 w59Var3 = (w59) list2.get(i13);
                                                                            int i14 = 0;
                                                                            while (true) {
                                                                                if (i14 < arrayList7222.size()) {
                                                                                    if (((TL_stars.TL_starsTopupOption) arrayList7222.get(i14)).store_product.equals(w59Var3.c)) {
                                                                                        tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) arrayList7222.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                } else {
                                                                                    tL_starsTopupOption2 = null;
                                                                                }
                                                                            }
                                                                            if (tL_starsTopupOption2 != null && (a3 = w59Var3.a()) != null) {
                                                                                tL_starsTopupOption2.currency = a3.c;
                                                                                d = d2;
                                                                                tL_starsTopupOption2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption2.currency)) * (a3.b / d2));
                                                                                tL_starsTopupOption2.loadingStorePrice = false;
                                                                            } else {
                                                                                d = d2;
                                                                            }
                                                                            i13++;
                                                                            d2 = d;
                                                                        }
                                                                    }
                                                                    if (sgbVar42.j != null) {
                                                                        for (int i15 = 0; i15 < sgbVar42.j.size(); i15++) {
                                                                            TL_stars.TL_starsTopupOption tL_starsTopupOption22 = (TL_stars.TL_starsTopupOption) sgbVar42.j.get(i15);
                                                                            if (tL_starsTopupOption22 != null && tL_starsTopupOption22.loadingStorePrice) {
                                                                                tL_starsTopupOption22.missingStorePrice = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    e38.f(sgbVar42.a).k(225, new Object[0]);
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    };
                    if (!vk0.h().j()) {
                        vk0.h().i.add(runnable3);
                        return;
                    } else {
                        runnable3.run();
                        return;
                    }
                }
                return;
            default:
                kq7.w1(sgbVar.a).f4((TLRPC.Updates) tLObject, false);
                return;
        }
    }
}
