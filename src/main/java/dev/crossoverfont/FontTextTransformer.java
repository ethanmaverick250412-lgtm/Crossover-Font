
package dev.crossoverfont;

import java.util.Locale;

public final class FontTextTransformer {
    private static final String ASCII =
        "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    private static final String RANKED =
        "𝘼𝘽𝘾𝘿𝙀𝙁𝙂𝙃𝙄𝙅𝙆𝙇𝙈𝙉𝙊𝙋𝙌𝙍𝙎𝙏𝙐𝙑𝙒𝙓𝙔𝙕" +
        "𝙖𝙗𝙘𝙙𝙚𝙛𝙜𝙝𝙞𝙟𝙠𝙡𝙢𝙣𝙤𝙥𝙦𝙧𝙨𝙩𝙪𝙫𝙬𝙭𝙮𝙯" +
        "𝟬𝟭𝟮𝟯𝟰𝟱𝟲𝟳𝟴𝟵";

    // Royal: script-inspired lettering
    private static final String ROYAL =
        "𝒜𝒷𝒸𝒹𝒺𝒻𝒼𝒽𝒾𝒿𝓀𝓁𝓂𝓃𝑜𝓅𝓆𝓇𝓈𝓉𝓊𝓋𝓌𝓍𝓎𝓏" +
        "𝒶𝒷𝒸𝒹𝑒𝒻𝑔𝒽𝒾𝒿𝓀𝓁𝓂𝓃𝑜𝓅𝓆𝓇𝓈𝓉𝓊𝓋𝓌𝓍𝓎𝓏" +
        "0123456789";

    // Inferno: full-width lettering
    private static final String INFERNO =
        "ＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ" +
        "ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚ" +
        "０１２３４５６７８９";

    // Frostbite: double-struck lowercase and distinctive uppercase
    private static final String FROSTBITE =
        "𝔸𝔹𝔻𝔼𝔽𝔾𝕀𝕁𝕂𝕃𝕄𝕆𝕊𝕋𝕌𝕍𝕎𝕏𝕐" +
        "𝕒𝕓𝕔𝕕𝕖𝕗𝕘𝕙𝕚𝕛𝕜𝕝𝕞𝕟𝕠𝕡𝕢𝕣𝕤𝕥𝕦𝕧𝕨𝕩𝕪𝕫" +
        "𝟘𝟙𝟚𝟛𝟜𝟝𝟞𝟟𝟠𝟡";

    // Cyber: monospace digital lettering
    private static final String CYBER =
        "𝙰𝙱𝙲𝙳𝙴𝙵𝙶𝙷𝙸𝙹𝙺𝙻𝙼𝙽𝙾𝙿𝚀𝚁𝚂𝚃𝚄𝚅𝚆𝚇𝚈𝚉" +
        "𝚊𝚋𝚌𝚍𝚎𝚏𝚐𝚑𝚒𝚓𝚔𝚕𝚖𝚗𝚘𝚙𝚚𝚛𝚜𝚝𝚞𝚟𝚠𝚡𝚢𝚣" +
        "𝟶𝟷𝟸𝟹𝟺𝟻𝟼𝟽𝟾𝟿";

    private static final String GOTHIC =
        "𝔄𝔅ℭ𝔇𝔈𝔉𝔊ℌℑ𝔍𝔎𝔏𝔐𝔑𝔒𝔓𝔔ℜ𝔖𝔗𝔘𝔙𝔚𝔛𝔜ℨ" +
        "𝔞𝔟𝔠𝔡𝔢𝔣𝔤𝔥𝔦𝔧𝔨𝔩𝔪𝔫𝔬𝔭𝔮𝔯𝔰𝔱𝔲𝔳𝔴𝔵𝔶𝔷" +
        "0123456789";

    private FontTextTransformer() {}

    public static String transform(String input, FontStyle style) {
        if (input == null || input.isEmpty() || style == null ||
            style == FontStyle.VANILLA) {
            return input;
        }

        if (style == FontStyle.RUNIC) {
            return toRunic(input);
        }

        String target = switch (style) {
            case RANKED -> RANKED;
            case ROYAL -> ROYAL;
            case INFERNO -> INFERNO;
            case FROSTBITE -> FROSTBITE;
            case CYBER -> CYBER;
            case GOTHIC -> GOTHIC;
            default -> ASCII;
        };

        int[] sourcePoints = ASCII.codePoints().toArray();
        int[] targetPoints = target.codePoints().toArray();

        if (sourcePoints.length != targetPoints.length) return input;

        StringBuilder result = new StringBuilder(input.length());

        input.codePoints().forEach(codePoint -> {
            int index = indexOf(sourcePoints, codePoint);
            if (index >= 0) {
                result.appendCodePoint(targetPoints[index]);
            } else {
                result.appendCodePoint(codePoint);
            }
        });

        return result.toString();
    }

    private static int indexOf(int[] values, int value) {
        for (int i = 0; i < values.length; i++) {
            if (values[i] == value) return i;
        }
        return -1;
    }

    private static String toRunic(String input) {
        String upper = input.toUpperCase(Locale.ROOT);
        StringBuilder result = new StringBuilder(upper.length());

        upper.codePoints().forEach(codePoint ->
            result.appendCodePoint(switch (codePoint) {
                case 'A' -> 0x16A8;
                case 'B' -> 0x16D2;
                case 'C', 'K', 'Q' -> 0x16B2;
                case 'D' -> 0x16DE;
                case 'E' -> 0x16D6;
                case 'F' -> 0x16A0;
                case 'G' -> 0x16B7;
                case 'H' -> 0x16BA;
                case 'I' -> 0x16C1;
                case 'J', 'Y' -> 0x16C3;
                case 'L' -> 0x16DA;
                case 'M' -> 0x16D7;
                case 'N' -> 0x16BE;
                case 'O' -> 0x16DF;
                case 'P' -> 0x16C8;
                case 'R' -> 0x16B1;
                case 'S' -> 0x16CA;
                case 'T' -> 0x16CF;
                case 'U', 'V', 'W' -> 0x16A2;
                case 'X', 'Z' -> 0x16C9;
                default -> codePoint;
            })
        );

        return result.toString();
    }
}
