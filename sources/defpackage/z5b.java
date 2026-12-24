package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class z5b extends v5b {
    public final TL_stars.starGiftAttributePattern c;

    public z5b(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.a = stargiftattributepattern.name;
        this.b = stargiftattributepattern.getRarityPermille();
        this.c = stargiftattributepattern;
    }
}
