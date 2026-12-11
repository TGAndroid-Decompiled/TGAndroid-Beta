package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xc0 implements Runnable {
    public final m72 a;

    public xc0(m72 m72Var) {
        this.a = m72Var;
    }

    @Override
    public final void run() {
        gm gmVar;
        m72 m72Var = this.a;
        am.g3(m72Var.E, 1000L);
        TLRPC.TL_emojiList tL_emojiList = m72Var.n;
        if (tL_emojiList != null && !tL_emojiList.document_id.isEmpty() && m72Var.x == 1.0f) {
            if (m72Var.y || ((gmVar = m72Var.b.k) != null && gmVar.C())) {
                int i = m72Var.w + 1;
                m72Var.w = i;
                m72Var.s++;
                if (i > tL_emojiList.document_id.size() - 1) {
                    m72Var.w = 0;
                }
                if (m72Var.s > 6) {
                    m72Var.s = 0;
                }
                pm pmVar = new pm(4, m72Var.r, tL_emojiList.document_id.get(m72Var.w).longValue());
                m72Var.a = pmVar;
                m72Var.d.setAnimatedEmojiDrawable(pmVar);
                int[] iArr = wc0.f0[m72Var.s];
                int i2 = iArr[0];
                int i3 = iArr[1];
                int i4 = iArr[2];
                int i5 = iArr[3];
                r65 r65Var = new r65();
                m72Var.f = r65Var;
                r65Var.d(i2, i3, i4, i5);
                m72Var.x = 0.0f;
                m72Var.b();
                m72Var.invalidate();
            }
        }
    }
}
