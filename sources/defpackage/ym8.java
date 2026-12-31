package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ym8 extends e6 {
    public final fn8 a;

    public ym8(fn8 fn8Var) {
        this.a = fn8Var;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        fn8 fn8Var = this.a;
        boolean[] zArr = fn8Var.x;
        CharSequence[] charSequenceArr = fn8Var.w;
        wu1 wu1Var = fn8Var.f;
        if (i == -1) {
            if (fn8Var.q0(true)) {
                fn8Var.finishFragment();
            }
        } else if (i == 1) {
            int i9 = 0;
            if (fn8Var.h0) {
                CharSequence[] charSequenceArr2 = {i72.m0(fn8Var.I)};
                i6 = ((e) fn8Var).currentAccount;
                ArrayList<fec> Z = cw6.e0(i6).Z(charSequenceArr2, true, true);
                CharSequence charSequence = charSequenceArr2[0];
                int size = Z.size();
                for (int i10 = 0; i10 < size; i10++) {
                    fec fecVar = Z.get(i10);
                    if (fecVar.offset + fecVar.length > charSequence.length()) {
                        fecVar.length = charSequence.length() - fecVar.offset;
                    }
                }
                kgc kgcVar = new kgc();
                q1d q1dVar = new q1d();
                kgcVar.todo = q1dVar;
                q1dVar.others_can_append = fn8Var.L;
                q1dVar.others_can_complete = fn8Var.N;
                q1dVar.title = new TLRPC.TL_textWithEntities();
                kgcVar.todo.title.text = charSequence.toString();
                kgcVar.todo.title.entities = Z;
                if (fn8Var.r != null) {
                    int i11 = 0;
                    i7 = 0;
                    while (true) {
                        int[] iArr = fn8Var.r;
                        if (i11 >= iArr.length) {
                            break;
                        }
                        i7 = Math.max(i7, iArr[i11]);
                        i11++;
                    }
                } else {
                    i7 = 0;
                }
                for (int i12 = 0; i12 < charSequenceArr.length; i12++) {
                    if (!TextUtils.isEmpty(i72.m0(charSequenceArr[i12]))) {
                        CharSequence[] charSequenceArr3 = {i72.m0(charSequenceArr[i12])};
                        i8 = ((e) fn8Var).currentAccount;
                        ArrayList<fec> Z2 = cw6.e0(i8).Z(charSequenceArr3, true, true);
                        CharSequence charSequence2 = charSequenceArr3[0];
                        int size2 = Z2.size();
                        for (int i13 = 0; i13 < size2; i13++) {
                            fec fecVar2 = Z2.get(i13);
                            if (fecVar2.offset + fecVar2.length > charSequence2.length()) {
                                fecVar2.length = charSequence2.length() - fecVar2.offset;
                            }
                        }
                        ?? tLObject = new TLObject();
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tLObject.title = tL_textWithEntities;
                        tL_textWithEntities.text = charSequence2.toString();
                        tLObject.title.entities = Z2;
                        int[] iArr2 = fn8Var.r;
                        if (iArr2 != null && i12 < iArr2.length) {
                            tLObject.id = iArr2[i12];
                        } else {
                            i7++;
                            tLObject.id = i7;
                        }
                        kgcVar.todo.list.add(tLObject);
                    }
                }
                if (wu1Var.f8()) {
                    sk.J(wu1Var.getParentActivity(), wu1Var.a(), new ga8(this, kgcVar, (byte) 11));
                    return;
                }
                fn8Var.i0.a(kgcVar);
                fn8Var.finishFragment();
            } else if (!fn8Var.P || fn8Var.a.getAlpha() == 1.0f) {
                CharSequence[] charSequenceArr4 = {i72.m0(fn8Var.I)};
                i2 = ((e) fn8Var).currentAccount;
                ArrayList<fec> Z3 = cw6.e0(i2).Z(charSequenceArr4, true, true);
                CharSequence charSequence3 = charSequenceArr4[0];
                int size3 = Z3.size();
                for (int i14 = 0; i14 < size3; i14++) {
                    fec fecVar3 = Z3.get(i14);
                    if (fecVar3.offset + fecVar3.length > charSequence3.length()) {
                        fecVar3.length = charSequence3.length() - fecVar3.offset;
                    }
                }
                ?? mfcVar = new mfc();
                soc socVar = new soc();
                mfcVar.poll = socVar;
                socVar.multiple_choice = fn8Var.O;
                socVar.quiz = fn8Var.P;
                socVar.public_voters = !fn8Var.K;
                socVar.question = new TLRPC.TL_textWithEntities();
                mfcVar.poll.question.text = charSequence3.toString();
                mfcVar.poll.question.entities = Z3;
                ArrayList arrayList = new ArrayList(fn8Var.n);
                int i15 = 0;
                while (i15 < charSequenceArr.length) {
                    if (TextUtils.isEmpty(i72.m0(charSequenceArr[i15]))) {
                        i5 = i9;
                    } else {
                        CharSequence[] charSequenceArr5 = new CharSequence[1];
                        charSequenceArr5[i9] = i72.m0(charSequenceArr[i15]);
                        i4 = ((e) fn8Var).currentAccount;
                        ArrayList<fec> Z4 = cw6.e0(i4).Z(charSequenceArr5, true, true);
                        CharSequence charSequence4 = charSequenceArr5[i9];
                        int size4 = Z4.size();
                        int i16 = i9;
                        while (i16 < size4) {
                            fec fecVar4 = Z4.get(i16);
                            int i17 = i9;
                            if (fecVar4.offset + fecVar4.length > charSequence4.length()) {
                                fecVar4.length = charSequence4.length() - fecVar4.offset;
                            }
                            i16++;
                            i9 = i17;
                        }
                        i5 = i9;
                        toc tocVar = new toc();
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                        tocVar.text = tL_textWithEntities2;
                        tL_textWithEntities2.text = charSequence4.toString();
                        tocVar.text.entities = Z4;
                        byte[] bArr = new byte[1];
                        tocVar.option = bArr;
                        bArr[i5] = (byte) (mfcVar.poll.answers.size() + 48);
                        if ((fn8Var.O || fn8Var.P) && zArr[i15]) {
                            arrayList.add(Integer.valueOf(mfcVar.poll.answers.size()));
                        }
                        mfcVar.poll.answers.add(tocVar);
                    }
                    i15++;
                    i9 = i5;
                }
                int i18 = i9;
                mfcVar.results = new apc();
                CharSequence m0 = i72.m0(fn8Var.J);
                if (m0 != null) {
                    mfcVar.results.solution = m0.toString();
                    CharSequence[] charSequenceArr6 = new CharSequence[1];
                    charSequenceArr6[i18] = m0;
                    i3 = ((e) fn8Var).currentAccount;
                    ArrayList<fec> Z5 = cw6.e0(i3).Z(charSequenceArr6, true, true);
                    if (Z5 != null && !Z5.isEmpty()) {
                        mfcVar.results.solution_entities = Z5;
                    }
                    if (!TextUtils.isEmpty(mfcVar.results.solution)) {
                        mfcVar.results.flags |= 16;
                    }
                }
                if (wu1Var.f8()) {
                    sk.J(wu1Var.getParentActivity(), wu1Var.a(), new ga8(this, (hgc) mfcVar, arrayList));
                    return;
                }
                fn8Var.i0.a(mfcVar);
                fn8Var.finishFragment();
            } else {
                int i19 = 0;
                while (i9 < zArr.length) {
                    if (!TextUtils.isEmpty(i72.m0(charSequenceArr[i9])) && zArr[i9]) {
                        i19++;
                    }
                    i9++;
                }
                if (i19 <= 0) {
                    for (int i20 = fn8Var.r0; i20 < fn8Var.r0 + fn8Var.H; i20++) {
                        rc9 N = fn8Var.c.N(i20);
                        if (N != null) {
                            View view = N.a;
                            if (view instanceof in8) {
                                in8 in8Var = (in8) view;
                                if (in8Var.getTop() > pm.M(40.0f)) {
                                    fn8Var.h.c(in8Var.getCheckBox());
                                    return;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
            }
        }
    }
}
