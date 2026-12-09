package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xc0 implements Runnable {
    public final p72 a;

    public xc0(p72 p72Var) {
        this.a = p72Var;
    }

    @Override
    public final void run() {
        hm hmVar;
        p72 p72Var = this.a;
        bm.g3(p72Var.E, 1000L);
        TLRPC.TL_emojiList tL_emojiList = p72Var.n;
        if (tL_emojiList != null && !tL_emojiList.document_id.isEmpty() && p72Var.x == 1.0f) {
            if (p72Var.y || ((hmVar = p72Var.b.k) != null && hmVar.C())) {
                int i = p72Var.w + 1;
                p72Var.w = i;
                p72Var.s++;
                if (i > tL_emojiList.document_id.size() - 1) {
                    p72Var.w = 0;
                }
                if (p72Var.s > 6) {
                    p72Var.s = 0;
                }
                qm qmVar = new qm(4, p72Var.r, tL_emojiList.document_id.get(p72Var.w).longValue());
                p72Var.a = qmVar;
                p72Var.d.setAnimatedEmojiDrawable(qmVar);
                int[] iArr = wc0.d0[p72Var.s];
                int i2 = iArr[0];
                int i3 = iArr[1];
                int i4 = iArr[2];
                int i5 = iArr[3];
                r65 r65Var = new r65();
                p72Var.f = r65Var;
                r65Var.d(i2, i3, i4, i5);
                p72Var.x = 0.0f;
                p72Var.b();
                p72Var.invalidate();
            }
        }
    }
}
