package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class ycb extends ucb {
    public final TL_stars.starGiftAttributePattern c;

    public ycb(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.a = stargiftattributepattern.name;
        this.b = stargiftattributepattern.getRarityPermille();
        this.c = stargiftattributepattern;
    }
}
