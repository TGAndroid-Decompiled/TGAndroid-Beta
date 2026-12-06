package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class x1b extends t1b {
    public final TL_stars.starGiftAttributePattern c;

    public x1b(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.a = stargiftattributepattern.name;
        this.b = stargiftattributepattern.getRarityPermille();
        this.c = stargiftattributepattern;
    }
}
