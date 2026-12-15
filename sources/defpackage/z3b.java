package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class z3b extends v3b {
    public final TL_stars.starGiftAttributePattern c;

    public z3b(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.a = stargiftattributepattern.name;
        this.b = stargiftattributepattern.getRarityPermille();
        this.c = stargiftattributepattern;
    }
}
