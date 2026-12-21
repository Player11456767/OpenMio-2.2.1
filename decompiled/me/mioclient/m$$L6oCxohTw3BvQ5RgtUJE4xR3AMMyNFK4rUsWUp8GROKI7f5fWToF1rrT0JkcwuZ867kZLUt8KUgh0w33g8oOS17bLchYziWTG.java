package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import me.mioclient.m..0SdB4W0WEjtmspqTMlQLGS4XG7qVImr4SHDiAvcizp24j7B4C69FsH96BGvg4XkEp9OvIzkKbxzRs4KDAEmcMNoJIUdNSrpJB;
import me.mioclient.m..Q2ERdZ3xRYod7FvlIkKynPG6KHLWrQoM5iordEXbaZEYXfQkcOqvxAKQyLvVZJCMKlr1nUMmH78xV93T7xzST9gkbYpDYQGwm;
import me.mioclient.m..TggFnAuggN57gWb4FVlE1QtDHZ4X5nrLVnezsI91TqMqELkyXJ7W0mKQq7zXzGK1lBS6KQrR1p6jxHxNvg5OCU7GdPs1BPrtl;
import me.mioclient.m..ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ;
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import me.mioclient.m..zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62;
import me.mioclient.m..zfldNZWJSxHy0Alw9Cqa3yNZ8WZ8yoJ6Drozs6MdqpmH0pR8ir3ZWdNM4n98DoQnCWQ1nIIZZy9nbFt2sNJRCEqD17MNg5oGe;
import me.mioclient.m..1j6Lftoh5VGhPR9gx8QueXPF6GC77KO8g8SpN8AQ0FPNI9fg7lXpPpbFSRbK41YvwoEWSA0UuegIqobPw1LKiGwGSANuSkSGo.m..VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW;
import me.mioclient.m..pnt6LUs5uRi3djZcBRBpySsv4Zz1FaZy32nH0v10mXpDMPRqcx0e5QjQsVzwEcpfkaF9OkyePnlh0NPQWwDktOsyKThjEnomU.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.math.BlockPos;

public class m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG
   extends ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM {
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$NiGKyjHc12N2op6In7ksShQqz1JpMcpYhlfYP0SMO2ZiC9aybpulxhUX3HBlP2hjfxfnYwqAjyc98YDvRq9KVUU9a20hFLpLN;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$I8FKHqXAYTxlV7UUhcTEdgtvdfYlNwOCH950W7IRW5DoEKc4MpLqxDd8Qx6rzMuzBMbpvragPz8Pwgr7eXJMbHX5MaPzbIKgM;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$rbabh2IsjFLRl3uViIMYuHPVK4ONTpb1QFgTkLP5vuq2zlFB3NVldOZH34vJFQdamxsbUv800irtgxtxQJ2bXduDIWTiWas88;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$uvl4lfS9PybHguC2DITcvzk53gaUGC0PRlgaTMAFEbDOy1wotUZRPhXEHeEi0Pbl27DzzpB7cloGp75Zn6CpTf4ftpcL2I7ul;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$8CV8a85SDAGQio9hjG9UlxmwRlH15JeGS2zjcAGXUngaSadL0HbsuMX4F5QqsMrNaavgjkIoPILl6ufPhLHoMp4RGvJ4KG5Qq;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$SrXzepvX8GanjxvprDBCgDOMqEquydMenNwj2AJq9yRTehLvS1AFhUHxg8w5d7H9hYsWAVtDTRj987Y2wdIlPQZqum43adH0f;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$duMTIMotc6QLdxvCqCjsvhguguO7tOqOUXX9RNH2Sv7dEHWgHHTztProJc3TO6oWSrFf373pdzrCnujaf76nReqJ0wJyKPmRz;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$q8iRgPuX9FUu5OZSyOsiDcSjtgCweC22zLLwwjHoVObb9GE0a16Ur4gOEHwuJhB9RxuGHDuHj8XCtoiJQ3bawaxOrUZajgvnx;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$CeRY27gJj2p9mGzZGPbHC9Wbp7j4YezMPOdmkA9wJoz8MwhCGG7TIS99oxTfzvk1NuhDtqIRGrBmffza0OqGW4zya58lSLxqP;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$z6hAfISAFCqSMdAe6DKr04TKb6AdU8tablp2hynnoP5mxEvqRBhvlgNQ7umCgaXY0Xi6iR0RxUV7J3CN6805CHgQVcKeOySSk;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$5ZoZyQCcLVEQlUdj2aEtw4Lqm9ddRhT7j74J5PrctFXrvwvRwh0L3ZyjdRihyBopAcUkE7amXs4kpzwhlAAMmq93lM9cem3SE;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$59Q72wzYWA0hskF5cf1VuXHvpj5OotPXRJzeR6tRyKbTQcd77juJinFvhSb33O8V0UngB2NgSqb260EEAlWkrbXLk1NTwlrhw;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$n8c4YwTP6BKGAgLR6R7f5m5vAR1RpxCcgMUDZk07FoxSeGRucNKcnaR2bCAKOUjEtLL51GrmBSY5kpSjkWYstZ8te4k8NrNNJ;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$02LkEZbyHet6qJxCQS7OxoOv8djPl12kdHXPtnLBEk9XfmKr2oKOJ2FgND7evPEQVnbf3K7Zs5nRKVgiUlVM5kuQQJAKflHMF;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$0rO2qukI60HrtcheJ0l9VKjq4uSW8CIQO8pLIa869OfzJCUJeVdQY7SB1EAaQ3nrnZWvZy6EyMs1Z1CPHmkyQ6Re9I5D7C9yg;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$LiYZa5aXEqw01cLBmwbNh8mw8ZwFUeRKbpbEEST5zVhAMTagU9sZOAHk2IOLXWe6vkLbWPbmkUNqOn0cejedbJwaSmY9cjbUY;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$RnGUx5HTx5hbGEDkSc3Z0bVO6Iglk6GTzdD2KGSplX3ELDvm3rjMgO9sxCsyUWwDxV8zzwUDbScpkI3LQTNKb37arqgfOwD39;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$ugXe1ylMqhjGNMeCkczhvvPOVAf7z1IgOMYGe3SCfIGbQNoyB7l5H7A7T03Xz51MMfNKOzxVIYT3vnVoiZX5uYASPiFh6tHL8;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$ZeCKs8Xc8vUwzmun5CXqilPCqqShg0f3AlpgdLou0uzlfIZsQpdGggYhDeCMu1rjKae8AICbcWM1yKbQVMaontKmi1gQn8cdW;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$nPgw3Cm70tQfq5inGcFs85x9N9Lrc86xIAlYiIHIdAlPkDfGq0GFTnUulKDJWiCadmWP38mAHdNqwvIf9SkSO2uYqWmofe1hb;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$JV7IJbFFH62OjYWyRQM6nT0X2KtSETWqTpM9MjWS4KJlwPrwkm3PCAPhi1fDvufsRky1cPAZWCvT7aVHQTFurcULMKUeE4ucK;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$xGu6Tz2GXNXOWK2CfkAFcAt19PJwT0eFan1fjsorVbF5WhlsjwVAUSZaORDMjh6qrT3PXcy9yTsEZJAOKRn1ZM0YImhsQ5dao;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$QLNUQoQEvcFdSaQaJjtbT0V0XyxjAsPdlVspUrOBy7gqPTSFbi66LkGVRlFW3ZRbVGYennbpQTUHiXizZmSetd9pMFRMGFkNu;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$fK0ezVOzRGuKLMNcwtmnNeqymElQpqwGm64hSeaTTKPphRQl8SgEeFPartG5dm1j6W5Enqyoj57gcaQLUffj0gb6wOVXoeLEt;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$TAOz53NWiMz9IZFtTwKVI6S62tGtWRmaEFrckWc3TBUIBgMimo28KPoWQEZKoYJt2RTMaLGwaeFLcwNAOIPNWWQZ3NXZ7Hh8x;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$MTBLfGq7wMTcqklZUyyYt3wucHLfZG1U6l73unsCC3JTiXb0uiszMsRB3jMveldCBpmB88xo2cRrupnqGjmbJH113ZyIP3osy;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$HNX3yVAotRmdmIURPjBCm2GlNXMQYdYQVUm3x1EVE56tnw3zFPJTCBok5ObJZenwgncON2oeJrSLxqAe6lS4TTm4H435AH1sk;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$WkoLSkFRjLRBW12sx10VcIaegN0rr83auaOQp4QzokDaWV0DqNiDPu4v93yHKC5BURrPPU9cu54VWEGkv5xG547DOTORs9qKX;
   public mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$OqGxEA4VPIC1sXtAiTRlyHsB2AJfbeOWUeoHazWpDkyCrxAAYZLGXie3ltZenXkHpMiQYomVNYbRu7MNy5WO4IIj994HkNtgA;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$Yiyh81uksMws9HnlPDoNpKXOs07LpFG4W8VajgjRiXuqwVIX0YplVIchqSTOdKY72OUapo9McEQNcRCBNcl7oLQ7Wd52nB86K;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$xw189H3OWtohSjXe8yPfqEFGc97ggvEdDI4rntaxdkAMEzzsKMtFQnQjQh7ULdM2ySnmdaVliNusPkEwACddnTOFyJPG3NZo3;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$RclKV50pGtU5CwEGqL7Mx9Azvh3Tqy0dlk8JPZxX4xxgy3tF5KRvhq4FUYaKdEntF7kheLVhpnso7sJJYmrykbePL25t7ilwb;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$XwZ3cfCfzYDY6RhTTMq15kec2n7jLxxciiQYvngOZYt6GKQAcTp11RDTF6uQHPiE62Nv6dfaxQJe8H11FV66KIfuAKw2a6FMs;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$O5QDOelK4DddTIwCtix4e07ZuylxB3xofZdtXrHXiTxJIGQyYDc2e2MsmhQK1Nx1HxzBV70GZ5bs1dmSmlfQX26LRFcFCzERa;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$sH92UKrrBDXWaX7qjsrJE8sDhVLwKRNlMdqpzMutwN856g0BzgGOV8cWBcLh5RZa4okja5F48SxU1w3H4D0UYlEpysMOI2s5j;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$6qvJcT0ZIGmjWjOHKQvePHa06dhZoAr8lvM6IkA6ZEkdzd7shhdzn2F88QE0kB5WdIaWm7gFtgcEXIozUReaZjgDaEV3uQ73P;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$WINVdYfliRfMT2IOyugZG80gaThkUZr8tPGjBdiKF3wjDY5Hg1i9A8Zm9E8MvyzHJWoK883yP6ctXxqTOD0xgmdmtD5MUCPIV;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$svagGdx0p25yyE5AJS6fpqVg8qnT2ttEh347oMh4iHYhdX3FB90B8tHBtU6y4YYqJX3UcpRDhTKQwOHi4fXHJcYKEMVlCUlUH;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$UYB5eK2gCdAniBbzJY2aMvCDtu1XCuZaXdvoyXskdU3O3nDzT9Rxriu2aGs4R6gqImsrfJPZbxhVM4gxPcqGLJhLCCrUrdyjM;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$XFmJe3wnxKzfPWjEo7O0eCtfnJRX25WBilSlUA8rUAw9jElATcpk1o8Fk2zIzr3AuZw2Ton3qnNIesUA0drfdzijVyd0XwAiY;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$tPvXj3kNeRYQm2WjSmRDnwDcK6qCHa8hfmqpfZwqO4XZI4ex1JksUcEvmo77iC0WLPttrBTpvfmYCuMfqY5ZNgTnMpUqhp8WE;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$95SfqwcotBQngm462IPliKLKISEl3ap17eWp9y71J9vh4inMuWHWzhOwt4s4FTpkcoBIy8S3kJROOtomqatF9TOBhVAqSKmwv;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$KKhnxwsmokMbaRtKPZYiuY4XUfq0YBYb47CqMF0Dobj78krs6gitGMRo4oin4xqIN7ZmLk8tGMCxDNtrRUYXKpHHv9itA5fsY;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$KolTV6AvVb5Z2tQirOOqtIPy3rMLEGB0iRxny6JBGRTV3v5jxNjPM9a9Nye2Pj507JTyhl7LOTbjdTKYdkTA9kntWPa42isX8;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$caHCZDTfhr67Krsl0j2w58jMxGt4k3eu1mjfI25BCdOmjuHrWwUF6arNUisr99JcY8c4Ijze6MyWZdYsA2LNfx4OTT96WwJt6;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$5l10pnTaD1yypC5NNGIkLnwcfLTP4DKp5NsO0A4sDDZLtIFyKg1k39tpwuGI6BVWsKYZ4TGIKpfgL3Nepjiamflt55jpCVMGz;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$lRNLz7Mlhrfl7iItdIMJAU2FPgTYuRECEJqRRNp304pZaPKdta6m59KcjOXsaLWypQ9JCJeyOxaqR8XftlUWb6oWDzwjIUoRw;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$ZMNSPStN70vGj4OKBj0yHz2ZUHd8La2ZkqeSPMc7iWAI0HHPL7E6TMwDwwO6xPWtQRiRfZNOxS565t7aMIQxLdAV5v7GRE9g7;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$z9VB6etm2oHxD8EGpio8ZeC9sTuNWxIWFyvoQ3saO1ey7zLirlQ1YBfjHscYRar3URNq8oFOVc7WRIb8SdBCfJdXzjFZpW1rO;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$fhKmCfMvYuw8qFrWOGIWTNdGACE5W9TjitV1mlqNkarMds3QzwAimgcMcNA9bPLAIzzIKD9i1E8lAWSzHp1AppG7sfOdf3ldJ;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$oxCcizZ5aeuje31ued3gTtJAbcxsxD5Ic5zAD9oZDErO2VaxWmdNXqb4Q5tPI2neIJYbWS6FozBALk6AGofpEGjP22iiR6UY6;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$2qtVsketLo90DXXCFP7Z3hqai6OT2URIMtj4cgBTcFjdIP3yJ2A3EbpB6XqBjL0NBYlMkBqbtd0NScj2Fx4FFRCAHrFOof7L3;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$6uFG9s54CchgJFR3Oh1whOz3N3VCUfsofA3g50V9XTnY9zciFNUN7pskoUqxzrcI5n0QJffN1QCK3wctgc07CCnyFPtsfhLLH;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$OWdgXoz69uzrpyR3HdHjs20haJCueZoXAKxh2iFyqnNBSBtCDKACFhEqEGvAZ2t1jRQT0jSR0jWiNIAs25O4yyHtU69e5IqmH;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$RZWZVMedFfTd28fR7T6aQgPSHY3RmGoJYTcEAUuDAQryoBPJZwfxcCzC79QNXwEksTk4cu3wUM1OfHlAR23f3UnC560H6SXxz;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$dVejJzFE3HDX0MNEYJsfYkIkTScuv2iiXq3TBXINFjrNYTP7QZ7iVnvZex9sorufyK22OKSu4xQ6aL6cr2IpCYlTcMCCkYDgS;
   public final mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 m$$EGtvxZr9dyjlRqbb5adgYS8SqGlis1c4kXmF6HRo0gpteWBScpBUnkjDMWeSY2tjXGnGwphTMfNfhudcHIlRgfz19dXSb4ztW;
   public boolean m$$cYzffqpD9EiIMvkzhXUpzR9ohLv64UkN9qCGeMRzl2AEzSnbuL7c347p78C6qYHR6p3rNclUF8bKv3c0cMQDp2y3YGtgSM9VM;
   public float m$$1z4BxWs2fYEbIB6MPq9U6SxvqElDQrrQT1p5XfSCozFISL98jlkvWSU8vwH1whEy7OX3xpDrV9PmqecE2W0bs1RdFy0sABgV4;
   public BlockPos m$$PL3piUhtZmqPDBugu9xnHJrZVpOzH3hSifwdQKRCe74e5mqa7K8gn8koFEReXLA664PeXK1DWyXBHZkl16X2fCWtjPmTqjyFy;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] e;
   public static final String[] f;
   public static final long[] g;
   public static final Integer[] h;
   public static final long[] i;
   public static final Long[] j;
   public static final Object[] m = new Object[99];
   public static final String[] n = new String[99];

   public m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG() {
      super(
         c(-3999, -24531),
         c(-4000, 25187),
         jEo7K9BsAz36gRbxJ6i1mDmSkJa8BzwTX7caII2qnw8vgoIevYisYjRmYdCkqs7lYHj7adVuoywOKqgS57Ow328sALR2lbOJQ.m$$XtgJIsAvjy86e16siXSqddXxNMGl7umoAoNkBPxloL1Bp3tXZdDnyIg3mRW0PTv5eREbrAhprBnBvEOxQCanJTrUpI3r8TbJr,
         new String[0]
      );
      f<"A">(this, 4021554523909802L);
      f<"t">(
         this,
         false,
         (
                  b(5935, 8769573594976727644L)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               )
               >>> (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     & b(590, 6613860692695983910L)
               )
            | (
                  b(31874, 2568457296800274893L)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               )
               << b(19240, 73035926974590561L)
                  - (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & b(590, 6613860692695983910L)
                  ),
         3448866935650449L
      );
      f<"t">(
         this.m$$2qtVsketLo90DXXCFP7Z3hqai6OT2URIMtj4cgBTcFjdIP3yJ2A3EbpB6XqBjL0NBYlMkBqbtd0NScj2Fx4FFRCAHrFOof7L3,
         this::m$$CSJGNKCrUvkmEPq1baLUnLXMUhcqVC6QXzwIg0kfei6dNRJeXrm6CvjxZWCSERjUIdBO66eNXHDRypHTSxiQtNUD3dO9dtKTQ,
         (
                  b(30431, 7381471295953327030L)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               )
               >>> (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     & b(590, 6613860692695983910L)
               )
            | (
                  b(1170, 5074491782295724497L)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               )
               << b(19240, 73035926974590561L)
                  - (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & b(590, 6613860692695983910L)
                  ),
         4290000104317530L
      );
      f<"t">(
         this.m$$O5QDOelK4DddTIwCtix4e07ZuylxB3xofZdtXrHXiTxJIGQyYDc2e2MsmhQK1Nx1HxzBV70GZ5bs1dmSmlfQX26LRFcFCzERa,
         c(-3995, 11221),
         b(13458, 585365861358440950L)
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               << 2
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               >>> 1
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               << 1,
         6001963045346048L
      );
      f<"t">(
         this.m$$RclKV50pGtU5CwEGqL7Mx9Azvh3Tqy0dlk8JPZxX4xxgy3tF5KRvhq4FUYaKdEntF7kheLVhpnso7sJJYmrykbePL25t7ilwb,
         c(-3993, -4581),
         (
               (
                           (b(7595, 2078671962485504197L) >>> b(19665, 8452955350994413975L) | b(21095, 5400091886624438018L) << b(2079, 4674196297542217065L))
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        )
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & b(6324, 7349849452764315075L)
                        )
                     << b(16578, 7386470746717316480L)
                  | (
                           (b(21095, 5400091886624438018L) >>> b(19665, 8452955350994413975L) | b(21095, 5400091886624438018L) << b(2079, 4674196297542217065L))
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        )
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & b(6324, 7349849452764315075L)
                        )
                     >>> b(13817, 9098257287857246392L)
            )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               << b(17373, 5681762468511803027L),
         6001963045346048L
      );
      f<"t">(
         this.m$$EGtvxZr9dyjlRqbb5adgYS8SqGlis1c4kXmF6HRo0gpteWBScpBUnkjDMWeSY2tjXGnGwphTMfNfhudcHIlRgfz19dXSb4ztW,
         c(-3994, 28485),
         (
               (
                           (b(21118, 4738204340135163688L) >>> b(16578, 7386470746717316480L) | b(9402, 7051387157119336925L) << b(30991, 4623646041876913245L))
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 << 3
                        )
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & b(6324, 7349849452764315075L)
                        )
                     >>> b(12918, 4289683754544535331L)
                  | (
                           (b(9402, 7051387157119336925L) >>> b(16578, 7386470746717316480L) | b(9402, 7051387157119336925L) << b(30991, 4623646041876913245L))
                              ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 << 3
                        )
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & b(6324, 7349849452764315075L)
                        )
                     << b(9683, 8558319606113763460L)
            )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               >>> b(8926, 2661959468690048945L),
         6001963045346048L
      );
      f<"t">(
         this.m$$CeRY27gJj2p9mGzZGPbHC9Wbp7j4YezMPOdmkA9wJoz8MwhCGG7TIS99oxTfzvk1NuhDtqIRGrBmffza0OqGW4zya58lSLxqP,
         c(-3996, -8878),
         (
               b(31486, 1990088587765833659L) >>> (5 & b(16578, 7386470746717316480L))
                  | b(2264, 4843409030368406968L) << b(19240, 73035926974590561L) - (5 & b(16578, 7386470746717316480L))
            )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
         6001963045346048L
      );
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      f();
      String[] var21 = new String[6];
      int var19 = 0;
      String var18;
      int var20 = (var18 = (String).m$$QberF3VvoDhOeMZtoeH0CNZlKiGeCjepGZwmjTzgKD4sLeNBIFs9hTzwYuj7Tx9J12SivTGiVzaMczfAZ7rrgDSChQxSGEk9q<"kJpuoKUnLXfsqXx52oOf",845870981>())
         .length();
      char var17 = '\f';
      int var25 = -1;

      label79:
      while (true) {
         byte var10000 = 24;
         String var10001 = var18.substring(++var25, var25 + var17);
         byte var10002 = -1;

         while (true) {
            label74: {
               char[] var49 = var10001.toCharArray();
               int var10004 = var49.length;
               int var22 = 0;
               byte var52 = var10000;
               var43 = var49;
               int var32 = var10004;
               byte var60;
               char[] var67;
               int var10006;
               if (var10004 <= 1) {
                  var67 = var49;
                  var60 = var10000;
                  var10006 = var22;
               } else {
                  var52 = var10000;
                  var32 = var10004;
                  if (var10004 <= var22) {
                     break label74;
                  }

                  var67 = var49;
                  var60 = var10000;
                  var10006 = var22;
               }

               while (true) {
                  var67[var10006] = (char)(var67[var10006] ^ var60 ^ switch (var22 % 7) {
                     case 0 -> 42;
                     case 1 -> 86;
                     case 2 -> 21;
                     case 3 -> 98;
                     case 4 -> 46;
                     case 5 -> 10;
                     default -> 36;
                  });
                  var22++;
                  if (var52 == 0) {
                     var10006 = var52;
                     var67 = var43;
                     var60 = var52;
                  } else {
                     if (var32 <= var22) {
                        break;
                     }

                     var67 = var43;
                     var60 = var52;
                     var10006 = var22;
                  }
               }
            }

            String var54 = new String(var43).intern();
            switch (var10002) {
               case 0:
                  var21[var19++] = var54;
                  if ((var25 += var17) >= var20) {
                     e = var21;
                     f = new String[6];
                     long var8 = 5961796148701224358L;
                     long[] var14 = new long[55];
                     int var11 = 0;
                     String var12;
                     int var13 = (var12 = (String).m$$QberF3VvoDhOeMZtoeH0CNZlKiGeCjepGZwmjTzgKD4sLeNBIFs9hTzwYuj7Tx9J12SivTGiVzaMczfAZ7rrgDSChQxSGEk9q<"ahFHMABImv7akakK6frn",798793099>())
                        .length();
                     byte var10 = 0;

                     label53:
                     while (true) {
                        byte var34 = var10;
                        var10 += 8;
                        byte[] var15 = var12.substring(var34, var10)
                           .getBytes(
                              (String).m$$QberF3VvoDhOeMZtoeH0CNZlKiGeCjepGZwmjTzgKD4sLeNBIFs9hTzwYuj7Tx9J12SivTGiVzaMczfAZ7rrgDSChQxSGEk9q<"BX40OYeUSIrpBVTfngis",544301862>()
                           );
                        long[] var27 = var14;
                        int var35 = var11++;
                        long var47 = (var15[0] & 255L) << 56
                           | (var15[1] & 255L) << 48
                           | (var15[2] & 255L) << 40
                           | (var15[3] & 255L) << 32
                           | (var15[4] & 255L) << 24
                           | (var15[5] & 255L) << 16
                           | (var15[6] & 255L) << 8
                           | var15[7] & 255L;
                        byte var55 = -1;

                        while (true) {
                           long var65 = var47 ^ var8;
                           switch (var55) {
                              case 0:
                                 var27[var35] = var65;
                                 if (var10 >= var13) {
                                    g = var14;
                                    h = new Integer[55];
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = b(
                                       4684, 5230357326372845312L
                                    );
                                    long var0 = 3912968324743405838L;
                                    long[] var6 = new long[3];
                                    int var3 = 0;
                                    String var4;
                                    int var5 = (var4 = (String).m$$QberF3VvoDhOeMZtoeH0CNZlKiGeCjepGZwmjTzgKD4sLeNBIFs9hTzwYuj7Tx9J12SivTGiVzaMczfAZ7rrgDSChQxSGEk9q<"Z5EBjo6DDNiLpepDcRVZ",1162436238>())
                                       .length();
                                    byte var2 = 0;

                                    do {
                                       byte var37 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var37, var2)
                                          .getBytes(
                                             (String).m$$QberF3VvoDhOeMZtoeH0CNZlKiGeCjepGZwmjTzgKD4sLeNBIFs9hTzwYuj7Tx9J12SivTGiVzaMczfAZ7rrgDSChQxSGEk9q<"kaRH8uQ0HeLbeSgEFZy1",1496208406>()
                                          );
                                       int var38 = var3++;
                                       var65 = (
                                             (var7[0] & 255L) << 56
                                                | (var7[1] & 255L) << 48
                                                | (var7[2] & 255L) << 40
                                                | (var7[3] & 255L) << 32
                                                | (var7[4] & 255L) << 24
                                                | (var7[5] & 255L) << 16
                                                | (var7[6] & 255L) << 8
                                                | var7[7] & 255L
                                          )
                                          ^ var0;
                                       byte var57 = -1;
                                       var6[var38] = var65;
                                    } while (var2 < var5);

                                    i = var6;
                                    j = new Long[3];
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = f<"A">(
                                       c(965, 7329079954694266072L), 6737535231232967L
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 var27[var35] = var65;
                                 if (var10 < var13) {
                                    continue label53;
                                 }

                                 var13 = (var12 = (String).m$$QberF3VvoDhOeMZtoeH0CNZlKiGeCjepGZwmjTzgKD4sLeNBIFs9hTzwYuj7Tx9J12SivTGiVzaMczfAZ7rrgDSChQxSGEk9q<"Z4VPkv68S4A8ngwYyl5a",425934188>())
                                    .length();
                                 var10 = 0;
                           }

                           byte var36 = var10;
                           var10 += 8;
                           var15 = var12.substring(var36, var10)
                              .getBytes(
                                 (String).m$$QberF3VvoDhOeMZtoeH0CNZlKiGeCjepGZwmjTzgKD4sLeNBIFs9hTzwYuj7Tx9J12SivTGiVzaMczfAZ7rrgDSChQxSGEk9q<"B4j9Bk1VI6mUJzWU9VGz",1666374956>()
                              );
                           var27 = var14;
                           var35 = var11++;
                           var47 = (var15[0] & 255L) << 56
                              | (var15[1] & 255L) << 48
                              | (var15[2] & 255L) << 40
                              | (var15[3] & 255L) << 32
                              | (var15[4] & 255L) << 24
                              | (var15[5] & 255L) << 16
                              | (var15[6] & 255L) << 8
                              | var15[7] & 255L;
                           var55 = 0;
                        }
                     }
                  }

                  var17 = var18.charAt(var25);
                  break;
               default:
                  var21[var19++] = var54;
                  if ((var25 += var17) < var20) {
                     var17 = var18.charAt(var25);
                     continue label79;
                  }

                  var20 = (var18 = (String).m$$QberF3VvoDhOeMZtoeH0CNZlKiGeCjepGZwmjTzgKD4sLeNBIFs9hTzwYuj7Tx9J12SivTGiVzaMczfAZ7rrgDSChQxSGEk9q<"eJuXBMnGrygdCxkdzwMJ",1865590600>())
                     .length();
                  var17 = '\b';
                  var25 = -1;
            }

            var10000 = 11;
            var10001 = var18.substring(++var25, var25 + var17);
            var10002 = 0;
         }
      }
   }

   public static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9574;
      if (h[var3] == null) {
         h[var3] = (int)(g[var3] ^ var1);
      }

      return h[var3];
   }

   public static Method x(long var0) {
      int var2 = u(var0);
      Object var3 = m[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = n[var2];
         int var5 = var4.indexOf(8);
         Class var6 = v(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         int var9 = -1;
         int var10 = var7;

         do {
            var9++;
            var10++;
         } while ((var10 = var4.indexOf(8, var10)) > -1);

         int var11;
         Class[] var12 = new Class[var11 = var9 - 1];
         Class var13 = null;
         var10 = var7 + 1;

         for (int var14 = 0; var14 < var9; var14++) {
            int var15 = var4.indexOf(8, var10);
            var13 = v(Long.parseLong(var4.substring(var10, var15), 36));
            if (var14 < var11) {
               var12[var14] = var13;
            }

            var10 = var15 + 1;
         }

         Class var21 = var6;

         while (true) {
            Method var24 = k(var21, var8, var13, var11, var12);
            if (var24 != null) {
               m[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = v(240455934389962L);
               break;
            }
         }

         var21 = var6;

         while (true) {
            Class[] var25;
            if ((var25 = var21.getInterfaces()) != null) {
               for (int var16 = 0; var16 < var25.length; var16++) {
                  Method var17 = l(var25[var16], var8, var13, var11, var12);
                  if (var17 != null) {
                     m[var2] = var17;
                     return var17;
                  }
               }
            }

            if (var21.getName().equals("java.lang.Object")) {
               StringBuffer var26 = new StringBuffer();
               var26.append("NoSuchMethodException in ").append(var6.getName()).append(' ').append(var13.getName()).append(' ').append(var8).append('(');
               int var27 = 0;

               while (var27 < var11) {
                  var26.append(var12[var27].getName());
                  if (++var27 < var11) {
                     var26.append(", ");
                  }
               }

               var26.append(')');
               throw new RuntimeException(var26.toString());
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = v(240455934389962L);
            }
         }
      }
   }

   public static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 24348) & 32767;
      if (j[var3] == null) {
         j[var3] = i[var3] ^ var1;
      }

      return j[var3];
   }

   public static String c(int var0, int var1) {
      int var2 = (var0 ^ -3995) & 65535;
      if (f[var2] == null) {
         char[] var3 = e[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 144;
            case 1 -> 252;
            case 2 -> 91;
            case 3 -> 186;
            case 4 -> 38;
            case 5 -> 120;
            case 6 -> 40;
            case 7 -> 10;
            case 8 -> 126;
            case 9 -> 88;
            case 10 -> 203;
            case 11 -> 52;
            case 12 -> 97;
            case 13 -> 32;
            case 14 -> 124;
            case 15 -> 215;
            case 16 -> 115;
            case 17 -> 139;
            case 18 -> 5;
            case 19 -> 111;
            case 20 -> 151;
            case 21 -> 220;
            case 22 -> 85;
            case 23 -> 19;
            case 24 -> 47;
            case 25 -> 213;
            case 26 -> 191;
            case 27 -> 98;
            case 28 -> 158;
            case 29 -> 188;
            case 30 -> 149;
            case 31 -> 141;
            case 32 -> 127;
            case 33 -> 61;
            case 34 -> 24;
            case 35 -> 102;
            case 36 -> 163;
            case 37 -> 239;
            case 38 -> 87;
            case 39 -> 223;
            case 40 -> 12;
            case 41 -> 177;
            case 42 -> 101;
            case 43 -> 73;
            case 44 -> 196;
            case 45 -> 209;
            case 46 -> 221;
            case 47 -> 26;
            case 48 -> 150;
            case 49 -> 76;
            case 50 -> 161;
            case 51 -> 28;
            case 52 -> 125;
            case 53 -> 238;
            case 54 -> 75;
            case 55 -> 212;
            case 56 -> 89;
            case 57 -> 11;
            case 58 -> 121;
            case 59 -> 244;
            case 60 -> 69;
            case 61 -> 14;
            case 62 -> 15;
            case 63 -> 29;
            case 64 -> 182;
            case 65 -> 116;
            case 66 -> 195;
            case 67 -> 253;
            case 68 -> 17;
            case 69 -> 113;
            case 70 -> 138;
            case 71 -> 232;
            case 72 -> 105;
            case 73 -> 185;
            case 74 -> 84;
            case 75 -> 55;
            case 76 -> 1;
            case 77 -> 2;
            case 78 -> 227;
            case 79 -> 49;
            case 80 -> 155;
            case 81 -> 218;
            case 82 -> 13;
            case 83 -> 171;
            case 84 -> 86;
            case 85 -> 46;
            case 86 -> 104;
            case 87 -> 201;
            case 88 -> 168;
            case 89 -> 180;
            case 90 -> 197;
            case 91 -> 169;
            case 92 -> 129;
            case 93 -> 154;
            case 94 -> 216;
            case 95 -> 16;
            case 96 -> 246;
            case 97 -> 193;
            case 98 -> 160;
            case 99 -> 152;
            case 100 -> 254;
            case 101 -> 230;
            case 102 -> 103;
            case 103 -> 58;
            case 104 -> 8;
            case 105 -> 63;
            case 106 -> 202;
            case 107 -> 187;
            case 108 -> 184;
            case 109 -> 39;
            case 110 -> 118;
            case 111 -> 128;
            case 112 -> 250;
            case 113 -> 31;
            case 114 -> 190;
            case 115 -> 114;
            case 116 -> 83;
            case 117 -> 181;
            case 118 -> 170;
            case 119 -> 162;
            case 120 -> 179;
            case 121 -> 4;
            case 122 -> 54;
            case 123 -> 234;
            case 124 -> 247;
            case 125 -> 74;
            case 126 -> 60;
            case 127 -> 173;
            case 128 -> 109;
            case 129 -> 70;
            case 130 -> 108;
            case 131 -> 226;
            case 132 -> 90;
            case 133 -> 77;
            case 134 -> 194;
            case 135 -> 222;
            case 136 -> 6;
            case 137 -> 217;
            case 138 -> 78;
            case 139 -> 192;
            case 140 -> 142;
            case 141 -> 224;
            case 142 -> 235;
            case 143 -> 206;
            case 144 -> 42;
            case 145 -> 241;
            case 146 -> 50;
            case 147 -> 48;
            case 148 -> 43;
            case 149 -> 112;
            case 150 -> 59;
            case 151 -> 243;
            case 152 -> 183;
            case 153 -> 237;
            case 154 -> 146;
            case 155 -> 82;
            case 156 -> 145;
            case 157 -> 251;
            case 158 -> 167;
            case 159 -> 68;
            case 160 -> 135;
            case 161 -> 9;
            case 162 -> 117;
            case 163 -> 65;
            case 164 -> 72;
            case 165 -> 51;
            case 166 -> 205;
            case 167 -> 64;
            case 168 -> 18;
            case 169 -> 165;
            case 170 -> 35;
            case 171 -> 0;
            case 172 -> 240;
            case 173 -> 7;
            case 174 -> 207;
            case 175 -> 236;
            case 176 -> 62;
            case 177 -> 56;
            case 178 -> 229;
            case 179 -> 123;
            case 180 -> 164;
            case 181 -> 25;
            case 182 -> 249;
            case 183 -> 3;
            case 184 -> 228;
            case 185 -> 122;
            case 186 -> 92;
            case 187 -> 176;
            case 188 -> 81;
            case 189 -> 30;
            case 190 -> 119;
            case 191 -> 204;
            case 192 -> 23;
            case 193 -> 95;
            case 194 -> 100;
            case 195 -> 66;
            case 196 -> 231;
            case 197 -> 53;
            case 198 -> 132;
            case 199 -> 225;
            case 200 -> 147;
            case 201 -> 198;
            case 202 -> 178;
            case 203 -> 199;
            case 204 -> 255;
            case 205 -> 107;
            case 206 -> 200;
            case 207 -> 214;
            case 208 -> 242;
            case 209 -> 159;
            case 210 -> 153;
            case 211 -> 44;
            case 212 -> 140;
            case 213 -> 96;
            case 214 -> 233;
            case 215 -> 67;
            case 216 -> 143;
            case 217 -> 37;
            case 218 -> 57;
            case 219 -> 27;
            case 220 -> 210;
            case 221 -> 189;
            case 222 -> 175;
            case 223 -> 156;
            case 224 -> 106;
            case 225 -> 172;
            case 226 -> 99;
            case 227 -> 148;
            case 228 -> 174;
            case 229 -> 131;
            case 230 -> 134;
            case 231 -> 33;
            case 232 -> 166;
            case 233 -> 36;
            case 234 -> 34;
            case 235 -> 130;
            case 236 -> 41;
            case 237 -> 21;
            case 238 -> 20;
            case 239 -> 219;
            case 240 -> 80;
            case 241 -> 208;
            case 242 -> 94;
            case 243 -> 71;
            case 244 -> 110;
            case 245 -> 133;
            case 246 -> 157;
            case 247 -> 93;
            case 248 -> 248;
            case 249 -> 45;
            case 250 -> 136;
            case 251 -> 245;
            case 252 -> 79;
            case 253 -> 137;
            case 254 -> 22;
            default -> 211;
         };
         int var5 = (var1 & 0xFF) - var4;
         if (var5 < 0) {
            var5 += 256;
         }

         int var6 = ((var1 & 65535) >>> 8) - var4;
         if (var6 < 0) {
            var6 += 256;
         }

         for (int var7 = 0; var7 < var3.length; var7++) {
            int var8 = var7 % 2;
            char var10002 = var3[var7];
            if (var8 == 0) {
               var3[var7] = (char)(var10002 ^ var5);
               var5 = ((var5 >>> 3 | var5 << 5) ^ var3[var7]) & 0xFF;
            } else {
               var3[var7] = (char)(var10002 ^ var6);
               var6 = ((var6 >>> 3 | var6 << 5) ^ var3[var7]) & 0xFF;
            }
         }

         f[var2] = new String(var3).intern();
      }

      return f[var2];
   }

   public static MethodHandle f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'M' && var6 != 'm' && var6 != 163 && var6 != 240) {
            var9 = x(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 't') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'A') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = w(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'M') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'm') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 163) {
               var7 = var0.findStaticGetter(var10, var16, var12);
            } else {
               var7 = var0.findStaticSetter(var10, var16, var12);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var7, var3.parameterCount() - 1, long.class);
      } catch (Exception var13) {
         StringBuilder var11 = new StringBuilder();
         var11.append(var13.getClass().getName())
            .append(" : ")
            .append(var8 != null ? var8.toString() : (var9 != null ? var9.toString() : " null "))
            .append(" : ")
            .append(var13.toString());
         throw new RuntimeException(var11.toString());
      }
   }

   public static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("f".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            "me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static Object f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = f(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static void f() {
      m[0] = "rU\u001c\u000fm\u000f|\\[\u0007j\u00141]\u0016F^\u000fjYg$o\u0018.HJ\u0004t\"\\Fg5LTPTj\u00007\u0011e\u0001\u0004\rc\u0004K}v\u0006iS+Z`\u0006H/wBP6W\u0018EjF\u0007e$OE\u0003*|V)jg\u0017~\u0005[Ay C\u001a}db\u001aMRQqQ\u0010i\u001a)y\u007f$U\u0017NDS%I";
      m[1] = boolean.class;
      n[1] = "java/lang/Boolean";
      m[2] = "(\u0002v=\u001fJ&\u000b15\u0018Qk\n|t\u001bB/P4\u001f1O'\t\b;\u0011`\b\u0006:\u0011\u0013I\r\u0013\t\u0018\u001eI\u000b4\u0013=BW\u0007P= &J\"\r\u001e6\u001bM&#\u000b!Ca*\u000fn\u0006%\u001c}#6\u0003NO23-g\u0010\u0014|V\u001c??\u00110Q*4\u001eV6\u001f)(\"C0%\u0016!.\\\f\u00041\u0016C";
      m[3] = "u\u0000+\u001e\b\u007f~\u000f:Qiqu\u0004>\u000b";
      m[4] = "\u0010Y\u0019f\u0017O\u001bV\b){L\u0015T\nfW";
      m[5] = "[7\u000f\nd3U>H\u0002c(\u0018?\u0005C\\ns\u0000E=>$d\u000bN\u0003:\u001a@>h\fF%X\u0002fQF\u0014z\u0005S6b\u0011\u0003;N\u0015i\u0019n0@=H\u0005n4p\fn\u0013G$Y&F\rO\u001eW1W\u0016u\u001fj\u000b\u007fmX\u0007l\nEk\u000e*w^>\b\u0001*[4YeQ9C>}\u0018o\u0003f\u0010`";
      m[6] = "(aRsAg(aE/Mh2*E1M}5[\u0011m\u001f";
      m[7] = "yYgH\u0018\u001awP @\u001f\u0001:Qm\u0001\u001c9]H\u001fLE9wf\u001ecD8Mr}OG\u0014QK\n\u00156B\\w>q$\u0003vV+\u001c99u]}]\u0007\u001f@qpS&\"BZ\n\u0013?\u0006qt9D8\u0010Qx\u0005sA\u0001-k\u0013v\u0001MM~\u0018W<F,N\u0007j0#`J\u0001aC<VI a)";
      m[8] = void.class;
      n[8] = "java/lang/Void";
      m[9] = "nlRbY\u007fecC->}phCf\u0005";
      m[10] = int.class;
      n[10] = "java/lang/Integer";
      m[11] = "t\u001d-HO\u000bt\u001d:\u0014C\u0004nV:\nC\u0011i'oU\u001a";
      m[12] = " >J\u000fA\u0005 >]SM\n:u]MM\u001f=\u0004\u000f\u0013\u0015[j8R@_\u001f\u0011n\u000b\u0013\u0015";
      m[13] = "}l\\S@@cdF\u001c'Ar\u007fKF\u0001G";
      m[14] = "|9\u0003sZRr0D{]I?1\t:I[}8cDdwB$eg\u0003|}+\u0014]B\\\"%cD\u000bjKdTqy\u000bU.Bd@\u000b\\8\\n^u!,\u007f&ZO\"\u0006zz}p%2\u0014&wR@2nIb\f\u007f\u0015dDiD(2OXG\u000fb\u0012gLpx`\u0018\u001c)~sviBYV";
      m[15] = "o!z'~\u0002o!m{r\rujmer\u0018r\u001b?;*\\";
      m[16] = "|\u0016\u007fE;wr\u001f8M<l?\u001eu\f\u0000mf\u001e\u0006`\u0004JX\u0007'P?Up7\u001c\u0010;\u007fCE\"l\u0010*[5 `\u001c[~*dQcVc 8x\u0001KI0\u001fn#)k<#\u0011d@]\u0001+_a}\\<<lb+`\u001b\u0019Ak(k)8C\u0002te%\u0010N3ZT\t\u0001Z8k_\u001d\u001a\u0010`";
      m[17] = "10\u0006\\\u0005m:?\u0017\u0013bu>#\u0011_Gd";
      m[18] = "&\u001dM?\u0016$-\u0012\\pk<>\u0015U9";
      m[19] = "\u000b\u007f`iX<\u0005v'a_'Hwj P\u00023h LV\u0002RJ{id=\u000er\u0017cF!#h\u000b^x%.#\nHX\u0004VH<QX`\u0010Qx~W\u0005UP\u001e6s6RI~^y\u0015\tM}AZ\u001f3S*cp\u00124o>2f;\u000fT?wc\u001c\u0007(,p\\\u0007\u0003\"6u\u0005\"\u000e.?L\\";
      m[20] = "a\u0016&G:^j\u00197\bFGe\u00191DxW";
      m[21] = "\u001e'x\u001deM\u001e'oAiB\u0004lo_iW\u0003\u001d>\u0005:\u0012";
      m[22] = "\f\u0006\u0014B^I\f\u0006\u0003\u001eRF\u0016M\u0003\u0000RS\u0011<RZ\u000b\u0010";
      m[23] = "C\u001de0=}C\u001drl1rYVrr1g^'#-c,";
      m[24] = "HH\u001bz0\u0010FA\\r7\u000b\u000b@\u00113\n\u0006k_\fTa\u001br\\\u007fpo)AO}[n\u0014|Kcz\u000f\bBAfV!5qNF.5<Qbx\"o\u0015i\u001f\r'\u001e2qT|rl6L\u0014\u0004t\t6]}\u0004C/,vi}p<\u001d]hvc2\u000fTLr&k3\u0017do\"5\u0016n}|M?";
      m[25] = "E\u0019\n3B[K\u0010M;E@\u0006\u0011\u0000zGyK.E\u0011\u001dC}=\u00138jE\u0010?\u0013,mgYJw\beAG\ru*geo\u0006]?hZg4m;\u001a\u0004lL\u001d\u001bnNC*|*B\u0006rMv1\u001cd|\u0006w\u0015l\u0006|1\u0012l^ak\u0016L<\\u_5\u0017\rfL\u0018\b|8B\u0006}LR\u0007r";
      m[26] = "\u001e4b|vS\u001e4u z\\\u0004\u007fu>zI\u0003\u000e$d+\u000e";
      m[27] = double.class;
      n[27] = "java/lang/Double";
      m[28] = "#\b1+\u0001?-\u0001v#\u0006$`\u0000;b\u0002\u0004(\u0014Ou*\u001d\u000f=|*:9\f:e38:\b;S\u0017_d$\u0017Y(&( \u0018y><\u0007$Yx\u000b\"!\u0014U+\u000e:\u0006\u0018#F\u0010 \u0004'$e\b\u001a6\u007f\u0005P'\u001b%-\u0004h1%g\t;(\u0003$1%\u001c-,'\u0015;\t] 1\u001b\",P(.";
      m[29] = "-kmlHv-kz0Dy7 z.Dl0Q+w\u001c)";
      m[30] = "\u0019%7tDv\u0019% (Hy\u0003n 6Hl\u0004\u001frh\u0010&";
      m[31] = "u\u0013I\nL}u\u0013^V@roX^H@gh)\u000f\u0016\u0015,";
      m[32] = "y%Y/b{r*H`\n{|%[";
      m[33] = float.class;
      n[33] = "java/lang/Float";
      m[34] = ",^g7\u0001\u0010'Qvxb\u001d2W";
      m[35] = "\u000eCbE\u0015Q\u0000J%M\u0012JMKh\f(Y\u0004`\"i\tY\u0004hy\u001f\u001bi\u0001\u0012\n~\u0010{Rw8l4dW~yF\u000er5H)R\u000fwZ\u0017\u0018Y1O&j'Q$tTq|E7o\u0012\u00116p\u0006y(\u0017 j/\b(w>zMNUL4`\u0004p\u0015Ayg?kTa(x\u000f\u000f!v>\\\u0010";
      m[36] = "K\u0001OM\u0012sK\u0001X\u0011\u001e|QJX\u000f\u001eiV;\r[G*";
      m[37] = "^\u0001>8\u0010-P\by0\u00176\u001d\t4q\u00107]\u0000Ul#\u0007|\\i?\f\rjUJ<\u000f\nX\u0015s\u0014\nwa%we\u000e\u0014_\b{\u0003\u0018vr+T;\u0000\u0004B\u0002T\u001e\u0014vZPqg\u000e\rX\"D8\u001f\u0001EUX#1\u000b\u0003-A\u0012\u001b3x,Dm\u001d\u0016\u0002\u0012I\u001c\u0001!d\u0002W6K\u000ff\\z>H";
      m[38] = "np3'\u0010Zpx)h}@h} %JFk\u007f";
      m[39] = "lx\rm[elx\u001a1Wjv3\u001a/W\u007fqBKp\u000f8";
      m[40] = "]\u001e?N\u0012\n]\u001e(\u0012\u001e\u0005GU(\f\u001e\u0010@$ySFU";
      m[41] = "!g2*^\u001e/nu\"Y\u0005bo8c\u0007\"(@(\u0010\u0007&\thh*D\u0001=VQ+f=\u000bQ(\u001fpF=TU*EE\u001fJX.v\u0007/kf7\u0005E&5^stGuDo\u000f\u000eG\u000eEj \u0003)'Gl~x\u0007\u0005xw\fU\t6Pos|5\rGq$z?#HU\u0012S?\u001fpl\ru";
      m[42] = "\"!U(\u001at\"!Bt\u0016{8jBj\u0016n?\u001b\u00132D";
      m[43] = "!h4\u0003\b^!h#_\u0004Q;##A\u0004D<Rw\u0019S";
      m[44] = "d\u0019\u0007L9(j\u0010@D>3'\u0011\r\u0005 )}Jet#r|.@\u00124-S\u001fks\u00127p/ZWd\u001dsMo@\n>:NGi`18LDy \u0003D,{P3?9\u0019\u001cp:\u0016z*SV\u0015$y\u001aB@\u0016~F\u0017PD\u0000)e\u0014\u0019o\u0000\u0016^\u000bmJ$\bz\u0005bu8-L\u0012FL\u0005";
      m[45] = "\u0012J}\u001b'B\u001cC:\u0013 YQBwR\u0002\u001b\u0010l+\u0019&y\b\u001c\u0011\u0000\u001f\u0018-H'#\u0004hKW\u0001E\u000f`2V\u001d0\u0005\u0019\rz !\u001b]Gh\u00019\u0005dHIf\u0010\u0019y\u0010ib\u0004<yOe8\u00159X%\u0017eA%w3z'N\u0005x\u0018Gc\u0001}\u001e\u0018\u0017<9\u001d\u001cHM\u001f\u0015&t\u0005F\u0004\"\t";
      m[46] = "+<D_GZ54^\u0010:J5";
      m[47] = "v#a\u001a\u0004\u001ah+{UL\u001ar!c\u0012E\u00012\u0001x\u0015Y\u001aq'e";
      m[48] = long.class;
      n[48] = "java/lang/Long";
      m[49] = "\u000b\\:zJ4\u0004[c\u0010H>\u0015,|yL5i\u001b?)Z+V\u0001`/3l\b\u0010oqHo\u0010\n6\u0010\u000e)\u0003\\i{\u0002m\u0019X\u0006";
      m[50] = "ub\u000eDaibo\u0019\\\u0019=\"#\u000ee\u007f\n_H,{xc|\u007f\tSg$MW(A@6H\u007f(KS2>~0\u000b_\u0011v>'\u0007f5P}8dr\u001fb]<fk\u001537-D^9hn\u0014a]*N}3x^hR_N[S\u0004MJ0]p4NP-\u000b(\u0015@\u007f\u000bVF\u0000UC\u001d:p;uq\u001cE%:s}v";
      m[51] = "1\u0005wZO\u001ffLy\u0014/B1\u000be\rCpeN>R\u001e'3\u0014l\u0012VZ3\u001ezT/";
      m[52] = "h*xGX\u0016=+~K2\fl5c^^>8v=\t\u000bigq9\u0007\nY? <\u00022";
      m[53] = "}!x{\f\u000211w$q\u001d,|}B\u0017*Q\u0017_\\\u0010Cr zt\u000f\u0004C\b[f(\u0016F [l;\u00120!C,71xaT \u000e\u0015^\"KC\u001a?l\u0002OA\u00035=h^c6\u0019f1gF5\n@\"@_6H\\\u0000=|;$C\u0015Cz\u0018\u0014@\u000f^,@5N xq. [\u001cn\u001d\u0018\u001b{.obM\u001a}\"\u0005";
      m[54] = "\u001e^~=Q\u000eMZmj1[L]ga]i\u001b\u0010;;1\u0001@QngJ\u0002XK7\u0006\u0001G_E|kK\u0001FK\u0007;KT\u001dNl7\u000fN\u0019!";
      m[55] = "x\u001f%np8j\u001f;>M>h\r!5!\f<@|i}[y\u00108+<*|\u0003:cM";
      m[56] = "\u0019\u001aH#\"\u0005\fE\u0015=]\u001f\\\rT\u0006;(!fv\u0018<A\u0002QS0#\u00063yr\"\u0004\u00146Qr(\u0017\u0010@Pjh\u001b3\b\u0010}d\"\u0017.Sb\u00076=\u001csf\u0005/7M\u0019w'\u001a\u001b\u0016@N\u0002\u0019\b0Si\u001b\u001aJ,q\u00148\u0017&3dj>4\u00160~whl7>QQ5\u0002\"+mGY4\u0019\u000b_F&a\u0018\rS,";
      m[57] = "wP_MKldX\u0016]6Sk\u0000\u0005uLOaa\u0005\u0006Gbja\u001exZiWV7\n\nGrA\u001dXx\\up=YjG|a\u0010Oq3F]\u0013\u0006H9fV\u0001QR]gK\u0017LxeT}\nW\t= g4~NiKC\u0004f\u0007N_g0Ew?fF\u0015uI^fy2|\bqG\u0002\u000b7\fo+U\u001fVG?#Ro\nLi'T\u0004\u0006\bs#;";
      m[58] = "^51v6\u0013\u000bu0?\rE_(f3SB_2bOk\u0013\u0001q7\u007f3B\u0004t\u000f";
      m[59] = "\u0012sU\u0012t\n\t(J\u001cKRGcYQ:X&\u001f\u0010v:x\u0017tuH2hP\u007fML.H[\u0013`S\"NR\u0005FM\fF/\u0006\u0010Nug\"%U|\nP\u0006\u0004\u0010jqg[0v\u001c/[\u0005\u001eP\u0014)\t\t0D\u0016\u0017U\u0011&\u0010h\u001bZT0v~\u000fz&&YU0\t\r\u0004\u0013|{hZ\u0001\u001b,q[[![M:\u000bS&+U9I\u00116F\u001d(M\tOP\u0015r^\u0013pJJt7";
      m[60] = "\u0002F4R-!\u0000AoJH;\u0017\u0017\u000b\u0003w\u0004A\u00011U*\u0004P^\u000brv\u0007[c$k3:k}\u0011u50DG\u0013Z\u0007\u001ct\u000b\ni#>zu\u0004R\u0017._\u00006~(\u0019\u0001j\u0004A3\u0017@}\u001fe\t7ap?]7\u000fdF7}\u00191dWhF\u0005#\u0004\u0005\u0010W5\u001e\\y\u001aD\u0003:\u0001{5;%>\u0003X;D*;CGV\u0004).RZ-\u000714\u000b;kA\"bTPg\u00058f;";
      m[61] = "(w\t)y\t0}\u0014*\u0014\u0013n`\u0013wO:\u000e7\u001ftxG,4\u0017Q.=\u0018#:P{\u001c\u000e7IQX+\t,7IdJ?p@|U\u0006\u001f\u0015\u0000zT8\bs\u0000/IJs\u001e iT\u0019>\"\bJ%L;-\tBU)\u00100\u000bufJ\u001b\u000f%W{I\u001a<FV_:\u0019)\u0002{u&\u001c2?\u0010oO{%\u0001/u\u0010}L";
      m[62] = "r\u001f$\u0006E\u0004dI%\u00187Y|W]\u0006\u000f\u0006+\u001fm^^\u0003.';X\r\u0002-\u0017c\t\b\u0007\u0015AeZ\t\u0004%\u00194_\f<";
      m[63] = "\u001c7m+\u0003\u0001\u000b:z3{UKv{-4tX1.5\u001b\u00018#-\u001a\u0019b(0H\n\u0000u(\u001dl%\u0019I\b1o\u0018C\r'fR\b\u001f\b)\"t\u001a*W'<w>7J\u00178V(\u0001^\u0017\u001fk\u0014%s\u000e\u0018)\u001a2M\u000e\u0000z\u000b<t\u000b`\\\u0012\u001fz+*g\u0013;i\u0005\u0016S-6R\u0019%XU\u001d\b]d-eEYXa\u0015h\u0001Z[5~dE@_Z";
      m[64] = "Lcz\u000fP\u0010Ho)[h\u000eOx'S\u0004<\u0018;w\tRkFcxV\u0006\r\u0012`vKh\u0010\u001b=.LW\nD;G";
      m[65] = "\u000f\u0014+@`r\u000f\u001e=\u0006\u0019j\r\u000b\"_uX\\F|\u0003&\u000f\u0002\u001b+\u0001c\u007f\u001b\u0011+[\u0019m\f\u001e{Bit\u0006\u001e!8{c\tN8Hbi\t\u0014BWzf\u0018\u000e?Wpp^w";
      m[66] = "IX57T-\u0013X:%3g\u001a\\9$Hp=S(3H\u001dHC$7RfK[>n3\"\u0016R=?H!\u000eHd^";
      m[67] = "v&E^Z\"rhU\u000637=u\u001d\u001akl_\u0005v9K?_#U%lk\u007f;M\u001ej;N)J\u0007A)QfB*V)]\u0019V8I0 cB,JjA0L/A\u001bN\bw?\u000e\f!\u0002\u0017P\u0003-r\u0015@\bB9w\u001ff%C\u0003T2E\nm7-\u001cgZMcL=j\"\u000f2-\u0007faK>)(JXO4-h,";
      m[68] = "k\u000b/G:e<B!\tZ8k\u0005=\u00106\n?@fOj]h\u001e`Lb&l\u00123\u0018Z";
      m[69] = "\u000esR[\n\u000f\u0001t\u000b1\u0012\u00130(\u0001^\u0017\u0005\u0000O\u0015\bJ\u0001\u0014p\u000fWLh";
      m[70] = "iN>\u0016\fZi\u001d<UgEy^<:7C\u0010C{\u001a\u0004c0\u0010\u0006\u0017ZI>;-4\nf.8=\t\u0000\u001f8+(9\u000e\u001a\u0013\n\b\u0014%Z:-/\u0013<\u0018;+/,\bJ\u0019\u001e\u001f\"W\u001e17\u007f7\u001cd\u0012<\u001dT+g\u0019\u0013(6\u0002Y\u0014(x\u0001\f\u0019\u0014\u0000\u0003R_C\u000bI,4#x9\u0011\u0000h[E(\n0T]M<IB";
      m[71] = "|g\u0016u4f)f\u0010y^|xx\rl2N(:W;^&tt\u0004j%%ln]\u000b";
      m[72] = "u-(\u0017a) .e\f_()dkre\"tzg\u0013.r|}\u0017";
      m[73] = "21*U\u0001063kRd$>({H\b\u0016jm\"\u0010ZA18r\u0016\u001e1(2rLd";
      m[74] = "^/&\u00062\u0019\u000bo'O\t@])R^uZg2V[nHGU'^yHZ.$Fc\u0011;3 \u00057\u0019\u000bkq\u00002!";
      m[75] = "|Zwa_%)[qm5?xElxY\r,\b1$\u0005ZiXufD+lKw.5";
      m[76] = "\u0017.\t/e\\\u0013,H(\u0000H\u001b7X2lzOr\u0001k1-\u0012!S.`\u0013\u0011t^3\u0000";
      m[77] = "~c8^6Vi=(U\t\u0003i 7Ye1=dm\u000f4f~ 4_v\u000fam8G\t";
      m[78] = "7-RwH\u0000gnA'.\u000f!2I#R\t'_\u0002s\u0011\u000bc8Wp\\\u0010]";
      m[79] = ">>>~\bYm:-)h\fl='\"\u0004>8q~|Rik3&x\u000e\u0007;p5(h";
      m[80] = "\u0015m3,HKOm<>/\u001aMk\f,K\u0006F\u0017m$_\u0012Jln<EK+";
      m[81] = "Q0\u0005k=\u001cS6QxT\u0015Iu%s?\u001b.p\u000fx+\u0016R}Sgo{\u0013u\u0002&;\u0010\u001f1\u0018\"T";
      m[82] = "Dfi\f\u0019\u001e\u0017w#Sg\u001d\u00075j;'7l~(\u001c\"\tt@~9*?kx_\u001e*4YB.SY;VgP\u0006\u001c3\u001aUZ\r!\u0013U\"m8\u0005\u0018\u001aTx.\u0001\u0013Yv-]\"\u001bH&(<\u00056K\u007fc?>8Lxb9#\u001fMU_\u0000\u0006\u001a\u0014Tl\"\u0000:Z&t>8=oAIcX\u0019[pr\u0018[\u0001A)\u0013\u0003\u0018\u001fQfx\u001e\u001d\u0000P\u0019";
      m[83] = "\u000b\u001ew\u001b6ZQ\u001ex\tQ\u0014\\\u0000k\u001f\u0016\u00045[w\u00028\u000bNXo\u0018aj\u000b\u001ew\u001b6ZQ\u001ex\tQ";
      m[84] = ".W}KM)9ZjS5}y\u0016tPlx2JKls`\bTdQWJ\u0016~9\rx#o[_\\U \u0004_;QuF6Z4Q\u000fj'GBuWH\u0005e{Lpb\u000fbTLgW<Zouw \tsl\u000bD]\u0015@}uV`'h\u007f[q'0@=GUU5paO\u000f nGi5S o\u0004=\u0005\u000bqj\u0001\u0005";
      m[85] = "~p;o@\u0000|w`w%\u001ak!amo2\u001fN\u001d_\u001b\u0016-64=z\u0012\u001ac\u0000|X6\"I\u0000`\u001e\u0003\u0001\\:I^\u0016\"L\u0006]c\u0018'Fi8Z\u0005\u0004p\tlT\u001b6c(V\u0019E\tn\u0004X_\u0007\u0001CfYT\u0005;0\u000byg\u0004\u000e2dk\u001dC\u001cc4w@%&0)lXO(g\u0018\u0006N\u001d;tgk\u001d\u001d7mY9D\u000f.l\":\\\u0015w\rd|OC(fh8UGG";
      m[86] = "C\u0005s\u0001oaF\u0016qI\u001euR\u0018j\u001frG\u0006\\0B\u001el^\u001ds\toiM\u001f;x||V]p\bevV\u0007\n";
      m[87] = "pnvjTRrh\"y=\\c=\u001b!Q\u0005a!zj\u0001\rfQ`\"\u0004\\wnz}\u00025";
      m[88] = "ZUB9\u00031\u000fV\u000f\"=6\u0002\u0017;1M*k\u0017DeT.T\r\u001bc=";
      m[89] = "\b+{JD1\f):M!%\u00042*WM\u0017Pws\u000f\u001d@\u000b\"#\t[0\u0012(#S!";
      m[90] = "( v)Zr-)3l4gf}\u0003-pA#5ugk`\u0013\u001c/*mO*\u0000s._2\u000b\u0003\u0012z\u0004H\u000b\u000b:Y]@ \u000b5kHp\t\u0017\rge;\u0018=;gVx-/{~PD{\u0000\u0007E\u000e`\u0006\t\u001aTF>\n:\u0016NI;\u00078tGJE\b>\u000eiU` \u001f+T\u0004^)\u001fz\u0015Wk(h:uDp(:J";
      m[91] = "v@n\u0004$>,L`HN?gPt3\fkz3V6s<\u0006DS\t\u0001\u0010\u0007\u0003s\u001e\u007f\u0004!7o;\u001e\u0015\u001a8K> \b\u0007M{\u001f\u0015\"\u0001\u0000lB~?/$u'w\u001e6.]\u00160\u0010p\u0006z\u0019\t \u000fE E\u0016+u%(\u0011'a\u000e\u0003I)\u000f9-\u0017{\u0014r?\rGj\u0012\u0005\u000bs zxs !@\u007f\u0013\u007fd;D\u0010";
      m[92] = ")pgQPp|qa]:j-o|HVX}#\"\u0013:k*xgO\u0004h\u007fuz/";
      m[93] = "8-z@K2</;G.&44+]B\u0014`qr\u0005\u0013C;$\"\u0003T3\".\"Y.";
      m[94] = "bAfuv\u0003`F=m\u0013\u00136@Zuw\u00016<>p#\u0012+]u +\u0015[";
      m[95] = ")<\u001d=\u0019{:4T-dJt&\u001d6\\f\u00076lz.%\u00020_;\u0002)&<g\t\"}?\u0019m}\u001eS<+H\u0003\u0003J\u0005oH~\u0007+/\n\u0016}YP>8Q\u0007 xz<@%=F%7r\u0005Us\u0004<j{\u0016mu<f<6W\u0003;g$5_\u0019\u0005\u0014 \u0000S\u0017*a5\u001e,'l\u007fG\u0014~'%A?[+(9-x\u0005d,6V{\u001d~uW";
      m[96] = "B,4e\u0001\u001eY=4f?\u0017\u0010j/zN\u001dq\u0016f]N=@}\u0003cF-\u0007v;gZ\r\f\u001a\u0016xV\u000b\u0005\f0fx\u0003x\u000ffe\u0001\"u,#W~\u0015Q\rfA\u0005\"\f9\u00007[\u001eR\u0017&?]L^92=c\u0010F/fCo\u001f\u00039\u0000U{?q//~DLZ\reW\u000f-\r\bm\u0007[\u0018W==9XMZ ]|\u0006KU>bfYM<";
      m[97] = "?sHaRB$bHblKm5{_'\u0010{I\u007fc\u0015QxZB^\u000e\u0011#u^m\u001c\u0017\nV\\2\b\u0013\u007fin;\u0017\u0015:|SJ\u0006C$A}d\u0017\u001e/t\u007fB-C|Cjf&l\u000b#MN\u0005\\3 ar5\u001f{A`bRb\u0002k\u0019L\u0015O\u0005(Pa\bQ\u001biYH(\u001f\u001eak\u0003\u0005M:gK|PL<k!<\r^(xZ?\u0015Dq\u0019Z:UG9&@eS.";
      m[98] = "]8\u0011\u001f\"|\u001c8\u0016^G+\u0001`\u0013\u0002.'8n\u0013\u0012*A\u001d>N\u0006?~\u0007aHo";
   }

   public static Field l(Class var0, String var1, Class var2) {
      Field var3 = k(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = l(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   public static Method l(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = k(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = l(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   public static Method k(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   public static Field k(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static Class v(long var0) {
      Class var3 = null;
      int var2 = u(var0);
      Object var4 = m[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(n[var2]);
            m[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public static Field w(long var0) {
      int var2 = u(var0);
      Object var3 = m[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = n[var2];
         int var5 = var4.indexOf(8);
         Class var6 = v(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = v(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = k(var10, var8, var9);
            if (var11 != null) {
               m[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = l(var12[var13], var8, var9);
                  if (var11 != null) {
                     m[var2] = var11;
                     return var11;
                  }
               }
            }

            if (var10.getName().equals("java.lang.Object")) {
               StringBuffer var17 = new StringBuffer();
               var17.append("NoSuchFieldException in ").append(var6.getName()).append(' ').append(var9.getName()).append(' ').append(var8);
               throw new RuntimeException(var17.toString());
            }

            var10 = var10.getSuperclass();
            if (var10 == null) {
               var10 = v(240455934389962L);
            }
         }
      }
   }

   public static int u(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (n[var2] != null) {
         return var2;
      } else {
         Object var3 = m[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 50;
               case 1 -> 20;
               case 2 -> 7;
               case 3 -> 37;
               case 4 -> 27;
               case 5 -> 58;
               case 6 -> 25;
               case 7 -> 23;
               case 8 -> 49;
               case 9 -> 47;
               case 10 -> 30;
               case 11 -> 6;
               case 12 -> 2;
               case 13 -> 38;
               case 14 -> 15;
               case 15 -> 4;
               case 16 -> 54;
               case 17 -> 1;
               case 18 -> 31;
               case 19 -> 13;
               case 20 -> 9;
               case 21 -> 16;
               case 22 -> 52;
               case 23 -> 57;
               case 24 -> 10;
               case 25 -> 33;
               case 26 -> 63;
               case 27 -> 14;
               case 28 -> 21;
               case 29 -> 28;
               case 30 -> 19;
               case 31 -> 5;
               case 32 -> 40;
               case 33 -> 29;
               case 34 -> 26;
               case 35 -> 62;
               case 36 -> 35;
               case 37 -> 22;
               case 38 -> 53;
               case 39 -> 24;
               case 40 -> 45;
               case 41 -> 12;
               case 42 -> 17;
               case 43 -> 61;
               case 44 -> 36;
               case 45 -> 8;
               case 46 -> 39;
               case 47 -> 48;
               case 48 -> 42;
               case 49 -> 51;
               case 50 -> 60;
               case 51 -> 0;
               case 52 -> 32;
               case 53 -> 44;
               case 54 -> 55;
               case 55 -> 41;
               case 56 -> 3;
               case 57 -> 34;
               case 58 -> 46;
               case 59 -> 43;
               case 60 -> 56;
               case 61 -> 11;
               case 62 -> 18;
               default -> 59;
            };
            int[] var5 = new int[6];

            for (int var6 = 0; var6 < 6; var6++) {
               int var7 = 7 * (5 - var6);
               int var8 = (int)(var0 >>> var7 & 127L);
               var8 -= var4;
               if (var8 < 0) {
                  var8 += 128;
               }

               var5[var6] = var8;
            }

            char[] var10 = ((String)var3).toCharArray();

            for (int var11 = 0; var11 < var10.length; var11++) {
               int var13 = var5[var11 % var5.length];
               if (var13 == 0) {
                  break;
               }

               var10[var11] = (char)(var10[var11] ^ var13);
            }

            n[var2] = new String(var10);
            return var2;
         }
      }
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      TggFnAuggN57gWb4FVlE1QtDHZ4X5nrLVnezsI91TqMqELkyXJ7W0mKQq7zXzGK1lBS6KQrR1p6jxHxNvg5OCU7GdPs1BPrtl param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$8CV8a85SDAGQio9hjG9UlxmwRlH15JeGS2zjcAGXUngaSadL0HbsuMX4F5QqsMrNaavgjkIoPILl6ufPhLHoMp4RGvJ4KG5Qq Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 04: ldc2_w 6622930119973905
      // 07: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c: checkcast java/lang/Boolean
      // 0f: ldc2_w 6918274579133151
      // 12: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: ifeq 40
      // 1a: aload 1
      // 1b: ldc2_w 4743845256902929
      // 1e: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/registry/entry/RegistryEntry; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: getstatic net/minecraft/entity/effect/StatusEffects.field_5919 Lnet/minecraft/registry/entry/RegistryEntry;
      // 26: if_acmpne 40
      // 29: goto 30
      // 2c: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2f: athrow
      // 30: aload 1
      // 31: ldc2_w 6434147596369545
      // 34: invokedynamic t (Ljava/lang/Object;J)V bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: goto 40
      // 3c: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 3f: athrow
      // 40: aload 0
      // 41: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$uvl4lfS9PybHguC2DITcvzk53gaUGC0PRlgaTMAFEbDOy1wotUZRPhXEHeEi0Pbl27DzzpB7cloGp75Zn6CpTf4ftpcL2I7ul Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 44: ldc2_w 6622930119973905
      // 47: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: checkcast java/lang/Boolean
      // 4f: ldc2_w 6918274579133151
      // 52: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: ifeq 80
      // 5a: aload 1
      // 5b: ldc2_w 4743845256902929
      // 5e: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/registry/entry/RegistryEntry; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: getstatic net/minecraft/entity/effect/StatusEffects.field_38092 Lnet/minecraft/registry/entry/RegistryEntry;
      // 66: if_acmpne 80
      // 69: goto 70
      // 6c: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 6f: athrow
      // 70: aload 1
      // 71: ldc2_w 6434147596369545
      // 74: invokedynamic t (Ljava/lang/Object;J)V bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: goto 80
      // 7c: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 7f: athrow
      // 80: return
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62(
      m$$V2Krh115dTil6CiDCChVxOfigKboUspdAAlSAGlM4OpVZIlKf1g2UO0CWiplcxxbxwWvjLygNFDkENfQ5lr9gS5JL6cOWS6qa = -100
   )
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      0SdB4W0WEjtmspqTMlQLGS4XG7qVImr4SHDiAvcizp24j7B4C69FsH96BGvg4XkEp9OvIzkKbxzRs4KDAEmcMNoJIUdNSrpJB var1
   ) {
      if (f<"t">(
         (Boolean)f<"t">(this.m$$caHCZDTfhr67Krsl0j2w58jMxGt4k3eu1mjfI25BCdOmjuHrWwUF6arNUisr99JcY8c4Ijze6MyWZdYsA2LNfx4OTT96WwJt6, 6622930119973905L),
         6918274579133151L
      )) {
         double var2 = f<"t">(
            f<"t">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724, 3938739495976974L),
            f<"t">(f<"t">(var1, 3528341723485674L), 5289539318119566L),
            6085213872592688L
         );
         float var4 = f<"t">(f<"t">(var1, 3528341723485674L), 3664592059328373L);

         label32: {
            try {
               if (var2 <= var4
                  && f<"t">(var1, 3528341723485674L)
                     != m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724) {
                  break label32;
               }
            } catch (InvalidIdentifierException var7) {
               throw a(var7);
            }

            this.m$$1z4BxWs2fYEbIB6MPq9U6SxvqElDQrrQT1p5XfSCozFISL98jlkvWSU8vwH1whEy7OX3xpDrV9PmqecE2W0bs1RdFy0sABgV4 = f<"A">(
               (
                     (
                                 (b(16991, 2472849384129324845L) >>> 5 | b(23221, 6582168241273077729L) << b(2522, 4238955015044246682L))
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       << b(16578, 7386470746717316480L)
                              )
                              - (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    & b(6324, 7349849452764315075L)
                              )
                           >>> b(32753, 3439297840683702931L)
                        | (
                                 (b(23221, 6582168241273077729L) >>> 5 | b(23221, 6582168241273077729L) << b(2522, 4238955015044246682L))
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       << b(16578, 7386470746717316480L)
                              )
                              - (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    & b(6324, 7349849452764315075L)
                              )
                           << b(4108, 5020835477940319556L)
                  )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     >>> b(12572, 5584748011104605270L),
               5218760895253955L
            );
            return;
         }

         float var5 = (float)(var2 / var4);
         float var6 = f<"t">(
               (Integer)f<"t">(this.m$$5l10pnTaD1yypC5NNGIkLnwcfLTP4DKp5NsO0A4sDDZLtIFyKg1k39tpwuGI6BVWsKYZ4TGIKpfgL3Nepjiamflt55jpCVMGz, 6622930119973905L),
               5679296929912569L
            )
            / f<"A">(
               (
                     (
                                 (b(31005, 9159833752877161577L) >>> 5 | b(21873, 8914220639450525722L) << b(22425, 865018041606927091L))
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       << b(7773, 4305911149009189680L)
                              )
                              - (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    & b(3697, 8667038050855889675L)
                              )
                           >>> b(795, 4214762286522738286L)
                        | (
                                 (b(21873, 8914220639450525722L) >>> 5 | b(21873, 8914220639450525722L) << b(2522, 4238955015044246682L))
                                    ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                       << b(16578, 7386470746717316480L)
                              )
                              - (
                                 āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                    & b(6324, 7349849452764315075L)
                              )
                           << b(1257, 8768594591145468298L)
                  )
                  ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     >>> b(6485, 7686756881160944677L),
               5218760895253955L
            );
         f<"t">(
            var1,
            var6
               + var5
                  * (
                     f<"A">(
                           (
                                    (int)(
                                          c(9347, 1583808716614368157L)
                                             - (
                                                āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                      >>> b(12572, 5584748011104605270L)
                                                   & b(6324, 7349849452764315075L)
                                             )
                                             - (
                                                āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                   & b(6324, 7349849452764315075L)
                                             )
                                       )
                                       & b(6324, 7349849452764315075L)
                                 )
                                 << b(12572, 5584748011104605270L)
                              | (int)(
                                    c(6378, 1344845426800773110L)
                                       - (
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                                >>> b(12572, 5584748011104605270L)
                                             & b(6324, 7349849452764315075L)
                                       )
                                       + (
                                          āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                             & b(6324, 7349849452764315075L)
                                       )
                                 )
                                 & b(6324, 7349849452764315075L),
                           5218760895253955L
                        )
                        - var6
                  ),
            4464875006955105L
         );
         this.m$$1z4BxWs2fYEbIB6MPq9U6SxvqElDQrrQT1p5XfSCozFISL98jlkvWSU8vwH1whEy7OX3xpDrV9PmqecE2W0bs1RdFy0sABgV4 = f<"t">(var1, 5941437452888873L);
      } else {
         this.m$$1z4BxWs2fYEbIB6MPq9U6SxvqElDQrrQT1p5XfSCozFISL98jlkvWSU8vwH1whEy7OX3xpDrV9PmqecE2W0bs1RdFy0sABgV4 = f<"A">(
            (
                     b(29230, 9101465550045632361L)
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  )
                  >>> (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & b(8559, 5971698524404253726L)
                  )
               | (
                     b(15075, 1665690674079899566L)
                        ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                  )
                  << b(24918, 306226308219323438L)
                     - (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           & b(590, 6613860692695983910L)
                     ),
            5218760895253955L
         );
      }
   }

   public boolean m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(ParticleEffect param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ldc2_w 4864369912843647
      // 04: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09: ifeq 2d
      // 0c: aload 0
      // 0d: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$Yiyh81uksMws9HnlPDoNpKXOs07LpFG4W8VajgjRiXuqwVIX0YplVIchqSTOdKY72OUapo9McEQNcRCBNcl7oLQ7Wd52nB86K Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 10: ldc2_w 6622930119973905
      // 13: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18: checkcast java/lang/Boolean
      // 1b: ldc2_w 6918274579133151
      // 1e: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: ifne 33
      // 26: goto 2d
      // 29: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2c: athrow
      // 2d: bipush 0
      // 2e: ireturn
      // 2f: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 32: athrow
      // 33: aload 0
      // 34: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$RclKV50pGtU5CwEGqL7Mx9Azvh3Tqy0dlk8JPZxX4xxgy3tF5KRvhq4FUYaKdEntF7kheLVhpnso7sJJYmrykbePL25t7ilwb Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 37: ldc2_w 6622930119973905
      // 3a: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: checkcast me/mioclient/m$$iundE9ZEO8yjuOY1ZivHkqcAs5RAg0wVllkVa4AODnyFqfDKm4i4a2wOkFTmfCv1HvHI0IQGbqKHT8dT1vYIxcWfGc2MU8jk1
      // 42: aload 1
      // 43: ldc2_w 5428697999167501
      // 46: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/particle/ParticleType; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: aload 0
      // 4c: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$xw189H3OWtohSjXe8yPfqEFGc97ggvEdDI4rntaxdkAMEzzsKMtFQnQjQh7ULdM2ySnmdaVliNusPkEwACddnTOFyJPG3NZo3 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 4f: ldc2_w 6622930119973905
      // 52: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: checkcast java/util/Collection
      // 5a: ldc2_w 4152233079060201
      // 5d: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: ifne 6d
      // 65: bipush 1
      // 66: goto 6e
      // 69: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 6c: athrow
      // 6d: bipush 0
      // 6e: ireturn
   }

   public boolean m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(EntityType param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ldc2_w 4864369912843647
      // 04: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09: ifeq 2d
      // 0c: aload 0
      // 0d: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$OWdgXoz69uzrpyR3HdHjs20haJCueZoXAKxh2iFyqnNBSBtCDKACFhEqEGvAZ2t1jRQT0jSR0jWiNIAs25O4yyHtU69e5IqmH Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 10: ldc2_w 6622930119973905
      // 13: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18: checkcast java/lang/Boolean
      // 1b: ldc2_w 6918274579133151
      // 1e: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: ifne 33
      // 26: goto 2d
      // 29: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2c: athrow
      // 2d: bipush 0
      // 2e: ireturn
      // 2f: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 32: athrow
      // 33: aload 0
      // 34: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$EGtvxZr9dyjlRqbb5adgYS8SqGlis1c4kXmF6HRo0gpteWBScpBUnkjDMWeSY2tjXGnGwphTMfNfhudcHIlRgfz19dXSb4ztW Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 37: ldc2_w 6622930119973905
      // 3a: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: checkcast me/mioclient/m$$iundE9ZEO8yjuOY1ZivHkqcAs5RAg0wVllkVa4AODnyFqfDKm4i4a2wOkFTmfCv1HvHI0IQGbqKHT8dT1vYIxcWfGc2MU8jk1
      // 42: aload 1
      // 43: aload 0
      // 44: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$RZWZVMedFfTd28fR7T6aQgPSHY3RmGoJYTcEAUuDAQryoBPJZwfxcCzC79QNXwEksTk4cu3wUM1OfHlAR23f3UnC560H6SXxz Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 47: ldc2_w 6622930119973905
      // 4a: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: checkcast java/util/Collection
      // 52: ldc2_w 4152233079060201
      // 55: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: ifne 65
      // 5d: bipush 1
      // 5e: goto 66
      // 61: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 64: athrow
      // 65: bipush 0
      // 66: ireturn
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: aload 1
      // 02: ldc2_w 3731677645035430
      // 05: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/entity/Entity; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a: sipush 22974
      // 0d: ldc2_w 6640055710573165791
      // 10: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.b (IJ)I
      // 13: getstatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 16: bipush 2
      // 17: ishl
      // 18: ixor
      // 19: getstatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 1c: bipush 1
      // 1d: iushr
      // 1e: ixor
      // 1f: getstatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 22: bipush 1
      // 23: ishl
      // 24: ixor
      // 25: ldc2_w 6869006313784007
      // 28: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: ifeq 72
      // 30: aload 1
      // 31: ldc2_w 3731677645035430
      // 34: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/entity/Entity; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: getstatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 3c: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 3f: if_acmpeq 72
      // 42: goto 49
      // 45: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 48: athrow
      // 49: aload 0
      // 4a: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$dVejJzFE3HDX0MNEYJsfYkIkTScuv2iiXq3TBXINFjrNYTP7QZ7iVnvZex9sorufyK22OKSu4xQ6aL6cr2IpCYlTcMCCkYDgS Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 4d: ldc2_w 6622930119973905
      // 50: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: getstatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.m$$8ylYmAda90E8bPDRzjbYp9Dg98kKpyMiaUnpQU4wywaZvp8NHstsF8s1yDzD3qZFkVRlZer2FZzl5zwdH58fhigaP64INAZd6 Lme/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;
      // 58: if_acmpne 72
      // 5b: goto 62
      // 5e: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 61: athrow
      // 62: aload 1
      // 63: ldc2_w 6434147596369545
      // 66: invokedynamic t (Ljava/lang/Object;J)V bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: goto 72
      // 6e: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 71: athrow
      // 72: return
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(
      me.mioclient.m..jTfyP3BMAPclRiBWzuPjFVLQ74jzFnNxnufxTWj4gMJqZ84HRVVNYVHTiIzNrf1hOasuciwwM7GV7ELakq2jOEudBfYKlAOnF.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: ldc2_w 6345175228869412
      // 004: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/network/packet/Packet; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 009: instanceof net/minecraft/network/packet/s2c/play/ChunkLoadDistanceS2CPacket
      // 00c: ifeq 040
      // 00f: aload 0
      // 010: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$MTBLfGq7wMTcqklZUyyYt3wucHLfZG1U6l73unsCC3JTiXb0uiszMsRB3jMveldCBpmB88xo2cRrupnqGjmbJH113ZyIP3osy Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 013: ldc2_w 6622930119973905
      // 016: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: checkcast java/lang/Boolean
      // 01e: ldc2_w 6918274579133151
      // 021: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ifeq 040
      // 029: goto 030
      // 02c: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 02f: athrow
      // 030: aload 1
      // 031: ldc2_w 6434147596369545
      // 034: invokedynamic t (Ljava/lang/Object;J)V bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: goto 040
      // 03c: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 03f: athrow
      // 040: aload 0
      // 041: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$tPvXj3kNeRYQm2WjSmRDnwDcK6qCHa8hfmqpfZwqO4XZI4ex1JksUcEvmo77iC0WLPttrBTpvfmYCuMfqY5ZNgTnMpUqhp8WE Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 044: ldc2_w 6622930119973905
      // 047: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: checkcast java/lang/Boolean
      // 04f: ldc2_w 6918274579133151
      // 052: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: ifeq 09e
      // 05a: sipush 20742
      // 05d: ldc2_w 1109180893715592317
      // 060: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.b (IJ)I
      // 063: getstatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 066: sipush 6324
      // 069: ldc2_w 7349849452764315075
      // 06c: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.b (IJ)I
      // 06f: iand
      // 070: ixor
      // 071: getstatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 074: sipush 12572
      // 077: ldc2_w 5584748011104605270
      // 07a: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.b (IJ)I
      // 07d: ishr
      // 07e: sipush 6324
      // 081: ldc2_w 7349849452764315075
      // 084: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.b (IJ)I
      // 087: iand
      // 088: isub
      // 089: ldc2_w 5816013415186433
      // 08c: invokedynamic A (IJ)Lme/mioclient/m$$lMcRaO6wUA7fAq8C7rFSq6SVNuoqQtLQGzyaCnOHIe10D09EEzkVXti2Z1Ro7PTzSKG2TM62uUCjhbwAwI3SMx0tXfi2U0vYY; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: getstatic me/mioclient/m$$lMcRaO6wUA7fAq8C7rFSq6SVNuoqQtLQGzyaCnOHIe10D09EEzkVXti2Z1Ro7PTzSKG2TM62uUCjhbwAwI3SMx0tXfi2U0vYY.m$$ty8j281AWhyS6juWYgQRe3g46vmEb30N5W6RwRXKdu1bUL1m0WCODcdJb12mdBO9O3MG2dOBThvdqiWzz7ueXcBHiTbBQtPM5 Lme/mioclient/m$$lMcRaO6wUA7fAq8C7rFSq6SVNuoqQtLQGzyaCnOHIe10D09EEzkVXti2Z1Ro7PTzSKG2TM62uUCjhbwAwI3SMx0tXfi2U0vYY;
      // 094: if_acmpeq 0a3
      // 097: goto 09e
      // 09a: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 09d: athrow
      // 09e: return
      // 09f: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0a2: athrow
      // 0a3: aload 1
      // 0a4: ldc2_w 6345175228869412
      // 0a7: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/network/packet/Packet; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: astore 3
      // 0ad: aload 3
      // 0ae: instanceof net/minecraft/network/packet/s2c/play/BlockUpdateS2CPacket
      // 0b1: ifeq 109
      // 0b4: aload 3
      // 0b5: checkcast net/minecraft/network/packet/s2c/play/BlockUpdateS2CPacket
      // 0b8: astore 2
      // 0b9: aload 0
      // 0ba: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$PL3piUhtZmqPDBugu9xnHJrZVpOzH3hSifwdQKRCe74e5mqa7K8gn8koFEReXLA664PeXK1DWyXBHZkl16X2fCWtjPmTqjyFy Lnet/minecraft/util/math/BlockPos;
      // 0bd: ifnull 109
      // 0c0: aload 2
      // 0c1: ldc2_w 3641559543408986
      // 0c4: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: aload 0
      // 0ca: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$PL3piUhtZmqPDBugu9xnHJrZVpOzH3hSifwdQKRCe74e5mqa7K8gn8koFEReXLA664PeXK1DWyXBHZkl16X2fCWtjPmTqjyFy Lnet/minecraft/util/math/BlockPos;
      // 0cd: invokevirtual net/minecraft/util/math/BlockPos.equals (Ljava/lang/Object;)Z
      // 0d0: ifne 0df
      // 0d3: goto 0da
      // 0d6: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0d9: athrow
      // 0da: return
      // 0db: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0de: athrow
      // 0df: aload 2
      // 0e0: ldc2_w 4809550312916495
      // 0e3: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/block/BlockState; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: getstatic net/minecraft/block/Blocks.field_10036 Lnet/minecraft/block/Block;
      // 0eb: ldc2_w 4523573328084478
      // 0ee: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: ifne 0fb
      // 0f6: return
      // 0f7: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0fa: athrow
      // 0fb: aload 0
      // 0fc: aconst_null
      // 0fd: putfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$PL3piUhtZmqPDBugu9xnHJrZVpOzH3hSifwdQKRCe74e5mqa7K8gn8koFEReXLA664PeXK1DWyXBHZkl16X2fCWtjPmTqjyFy Lnet/minecraft/util/math/BlockPos;
      // 100: aload 1
      // 101: ldc2_w 6434147596369545
      // 104: invokedynamic t (Ljava/lang/Object;J)V bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: aload 1
      // 10a: ldc2_w 6345175228869412
      // 10d: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/network/packet/Packet; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: astore 3
      // 113: aload 3
      // 114: instanceof net/minecraft/network/packet/s2c/play/EntitySpawnS2CPacket
      // 117: ifeq 15c
      // 11a: aload 3
      // 11b: checkcast net/minecraft/network/packet/s2c/play/EntitySpawnS2CPacket
      // 11e: astore 2
      // 11f: aload 2
      // 120: ldc2_w 5400819744097575
      // 123: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/entity/EntityType; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: getstatic net/minecraft/entity/EntityType.field_6110 Lnet/minecraft/entity/EntityType;
      // 12b: if_acmpne 15c
      // 12e: aload 0
      // 12f: aload 2
      // 130: ldc2_w 6569637985688411
      // 133: invokedynamic t (Ljava/lang/Object;J)D bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: aload 2
      // 139: ldc2_w 6328400682868315
      // 13c: invokedynamic t (Ljava/lang/Object;J)D bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: aload 2
      // 142: ldc2_w 5137507426980223
      // 145: invokedynamic t (Ljava/lang/Object;J)D bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: ldc2_w 4591186005151508
      // 14d: invokedynamic A (DDDJ)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: putfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$PL3piUhtZmqPDBugu9xnHJrZVpOzH3hSifwdQKRCe74e5mqa7K8gn8koFEReXLA664PeXK1DWyXBHZkl16X2fCWtjPmTqjyFy Lnet/minecraft/util/math/BlockPos;
      // 155: goto 15c
      // 158: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 15b: athrow
      // 15c: return
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      m$$52ZWf5d2CsP7zDPm81MiBiVAZG3WqWkx7ge7dmEtqnRj3aS52x2UJxFmC5hV8RUVVJTX1xtT4AOT9F6iv9b85jQyeU8aVOIql var1
   ) {
      try {
         if (f<"t">(
            (Boolean)f<"t">(this.m$$svagGdx0p25yyE5AJS6fpqVg8qnT2ttEh347oMh4iHYhdX3FB90B8tHBtU6y4YYqJX3UcpRDhTKQwOHi4fXHJcYKEMVlCUlUH, 6622930119973905L),
            6918274579133151L
         )) {
            f<"t">(var1, 6434147596369545L);
         }
      } catch (InvalidIdentifierException var2) {
         throw a(var2);
      }
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      Q2ERdZ3xRYod7FvlIkKynPG6KHLWrQoM5iordEXbaZEYXfQkcOqvxAKQyLvVZJCMKlr1nUMmH78xV93T7xzST9gkbYpDYQGwm param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: ldc2_w 4939948994565862
      // 04: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/client/particle/Particle; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09: astore 2
      // 0a: aload 2
      // 0b: instanceof net/minecraft/client/particle/ExplosionLargeParticle
      // 0e: ifne 1f
      // 11: aload 2
      // 12: instanceof net/minecraft/client/particle/ExplosionSmokeParticle
      // 15: ifeq 50
      // 18: goto 1f
      // 1b: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 1e: athrow
      // 1f: aload 0
      // 20: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$xGu6Tz2GXNXOWK2CfkAFcAt19PJwT0eFan1fjsorVbF5WhlsjwVAUSZaORDMjh6qrT3PXcy9yTsEZJAOKRn1ZM0YImhsQ5dao Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 23: ldc2_w 6622930119973905
      // 26: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: checkcast java/lang/Boolean
      // 2e: ldc2_w 6918274579133151
      // 31: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: ifeq 50
      // 39: goto 40
      // 3c: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 3f: athrow
      // 40: aload 1
      // 41: ldc2_w 6434147596369545
      // 44: invokedynamic t (Ljava/lang/Object;J)V bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: goto 50
      // 4c: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4f: athrow
      // 50: aload 0
      // 51: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$rbabh2IsjFLRl3uViIMYuHPVK4ONTpb1QFgTkLP5vuq2zlFB3NVldOZH34vJFQdamxsbUv800irtgxtxQJ2bXduDIWTiWas88 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 54: ldc2_w 6622930119973905
      // 57: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: checkcast java/lang/Boolean
      // 5f: ldc2_w 6918274579133151
      // 62: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: ifeq 88
      // 6a: aload 2
      // 6b: instanceof net/minecraft/client/particle/SpellParticle
      // 6e: ifeq 88
      // 71: goto 78
      // 74: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 77: athrow
      // 78: aload 1
      // 79: ldc2_w 6434147596369545
      // 7c: invokedynamic t (Ljava/lang/Object;J)V bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: goto 88
      // 84: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 87: athrow
      // 88: return
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW var1
   ) {
      this.m$$cYzffqpD9EiIMvkzhXUpzR9ohLv64UkN9qCGeMRzl2AEzSnbuL7c347p78C6qYHR6p3rNclUF8bKv3c0cMQDp2y3YGtgSM9VM = true;
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      zfldNZWJSxHy0Alw9Cqa3yNZ8WZ8yoJ6Drozs6MdqpmH0pR8ir3ZWdNM4n98DoQnCWQ1nIIZZy9nbFt2sNJRCEqD17MNg5oGe param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: ldc2_w 3967639914985227
      // 04: invokedynamic t (Ljava/lang/Object;J)Lnet/minecraft/entity/Entity; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09: instanceof net/minecraft/entity/ItemEntity
      // 0c: ifeq 43
      // 0f: aload 0
      // 10: ldc2_w 4348558032197779
      // 13: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18: ifne 43
      // 1b: goto 22
      // 1e: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 21: athrow
      // 22: aload 0
      // 23: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$2qtVsketLo90DXXCFP7Z3hqai6OT2URIMtj4cgBTcFjdIP3yJ2A3EbpB6XqBjL0NBYlMkBqbtd0NScj2Fx4FFRCAHrFOof7L3 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 26: ldc2_w 6622930119973905
      // 29: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: checkcast java/lang/Boolean
      // 31: ldc2_w 6918274579133151
      // 34: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: ifne 48
      // 3c: goto 43
      // 3f: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 42: athrow
      // 43: return
      // 44: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 47: athrow
      // 48: bipush 0
      // 49: istore 2
      // 4a: getstatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 4d: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 50: ldc2_w 5572653929951329
      // 53: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Iterable; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: ldc2_w 5549157749266286
      // 5b: invokedynamic t (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: astore 3
      // 61: aload 3
      // 62: ldc2_w 6193177029620624
      // 65: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: ifeq bb
      // 6d: aload 3
      // 6e: ldc2_w 5114187875760868
      // 71: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: checkcast net/minecraft/entity/Entity
      // 79: astore 4
      // 7b: aload 4
      // 7d: instanceof net/minecraft/entity/ItemEntity
      // 80: ifeq b8
      // 83: iload 2
      // 84: iinc 2 1
      // 87: aload 0
      // 88: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$6uFG9s54CchgJFR3Oh1whOz3N3VCUfsofA3g50V9XTnY9zciFNUN7pskoUqxzrcI5n0QJffN1QCK3wctgc07CCnyFPtsfhLLH Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 8b: ldc2_w 6622930119973905
      // 8e: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: checkcast java/lang/Integer
      // 96: ldc2_w 5679296929912569
      // 99: invokedynamic t (Ljava/lang/Object;J)I bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: if_icmple b8
      // a1: goto a8
      // a4: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // a7: athrow
      // a8: aload 1
      // a9: ldc2_w 6434147596369545
      // ac: invokedynamic t (Ljava/lang/Object;J)V bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: goto bb
      // b4: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // b7: athrow
      // b8: goto 61
      // bb: return
   }

   public boolean m$$c8VtOwAEWqbnoE3tu6rdJn0fvDDKX0QL0C2IPdgINlPGbpEJjBlXKnZZEAdc1echpkpOAX2NSbPBtYDgj1cPMs0NdpPNBcmvE(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ldc2_w 4864369912843647
      // 04: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09: ifeq 78
      // 0c: aload 0
      // 0d: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$q8iRgPuX9FUu5OZSyOsiDcSjtgCweC22zLLwwjHoVObb9GE0a16Ur4gOEHwuJhB9RxuGHDuHj8XCtoiJQ3bawaxOrUZajgvnx Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 10: ldc2_w 6622930119973905
      // 13: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18: checkcast java/lang/Boolean
      // 1b: ldc2_w 6918274579133151
      // 1e: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: ifeq 78
      // 26: goto 2d
      // 29: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2c: athrow
      // 2d: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$JtS6y3OKtFrQBGPhp1gae1DLvN1o1q0CdA2l8YvkOM7MOgIwqYlQCSkJtW7xplPv6MutK1dKT8LRXJ59kItBpnJbycC0MEz7C Lme/mioclient/m$$bKvYSCMB2xLm5a3SyAUQBdb3esV2gUrZXuh7tJYmyQBIi0PFMYyU2HgfLQM4xUgyFQtWOdSNY84aj1XD660ZZV3NK5ImvNRC5;
      // 30: getfield me/mioclient/m$$bKvYSCMB2xLm5a3SyAUQBdb3esV2gUrZXuh7tJYmyQBIi0PFMYyU2HgfLQM4xUgyFQtWOdSNY84aj1XD660ZZV3NK5ImvNRC5.m$$t6r5e459YdHSKou37sKtFxdaKJ4fGbp9wJye0396BfxiqjkP4lK33z9yJZBEdhYBe2CvwTq65iocuMeWSUkr5rZ6FqTr4IqR9 Z
      // 33: ifne 78
      // 36: goto 3d
      // 39: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 3c: athrow
      // 3d: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$JtS6y3OKtFrQBGPhp1gae1DLvN1o1q0CdA2l8YvkOM7MOgIwqYlQCSkJtW7xplPv6MutK1dKT8LRXJ59kItBpnJbycC0MEz7C Lme/mioclient/m$$bKvYSCMB2xLm5a3SyAUQBdb3esV2gUrZXuh7tJYmyQBIi0PFMYyU2HgfLQM4xUgyFQtWOdSNY84aj1XD660ZZV3NK5ImvNRC5;
      // 40: getfield me/mioclient/m$$bKvYSCMB2xLm5a3SyAUQBdb3esV2gUrZXuh7tJYmyQBIi0PFMYyU2HgfLQM4xUgyFQtWOdSNY84aj1XD660ZZV3NK5ImvNRC5.m$$a3qcWmacuu2a0vwsi4RmEzyQiHzp11joDO1Au10HYlzWmTi190jlMmGksXtwEoS0Xwa30eShEpoVX5zKeDnZ5HRhYLkYky0Pt Z
      // 43: ifne 78
      // 46: goto 4d
      // 49: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4c: athrow
      // 4d: aload 0
      // 4e: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$CeRY27gJj2p9mGzZGPbHC9Wbp7j4YezMPOdmkA9wJoz8MwhCGG7TIS99oxTfzvk1NuhDtqIRGrBmffza0OqGW4zya58lSLxqP Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 51: ldc2_w 6622930119973905
      // 54: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: checkcast java/lang/Float
      // 5c: ldc2_w 4114776036200123
      // 5f: invokedynamic t (Ljava/lang/Object;J)F bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: fconst_0
      // 65: fcmpl
      // 66: ifne 78
      // 69: goto 70
      // 6c: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 6f: athrow
      // 70: bipush 1
      // 71: goto 79
      // 74: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 77: athrow
      // 78: bipush 0
      // 79: ireturn
   }

   public float m$$U1Q9B9uo6gt06X3NAAJVVbyKBPnygd3jLibTRyFvPpZ1ntDxIcUt3sLBnadFJx5UsJADllIUsCS1UsxWw2360egsnJIMTdDue(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ldc2_w 4864369912843647
      // 04: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09: ifeq 2d
      // 0c: aload 0
      // 0d: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$KKhnxwsmokMbaRtKPZYiuY4XUfq0YBYb47CqMF0Dobj78krs6gitGMRo4oin4xqIN7ZmLk8tGMCxDNtrRUYXKpHHv9itA5fsY Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 10: ldc2_w 6622930119973905
      // 13: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18: checkcast java/lang/Boolean
      // 1b: ldc2_w 6918274579133151
      // 1e: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: ifne 55
      // 26: goto 2d
      // 29: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2c: athrow
      // 2d: sipush 8521
      // 30: ldc2_w 6460224572062696495
      // 33: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.b (IJ)I
      // 36: getstatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 39: bipush 2
      // 3a: ishl
      // 3b: ixor
      // 3c: getstatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 3f: bipush -1
      // 40: ixor
      // 41: iload 1
      // 42: ior
      // 43: isub
      // 44: iload 1
      // 45: bipush 1
      // 46: iushr
      // 47: ixor
      // 48: ldc2_w 5218760895253955
      // 4b: invokedynamic A (IJ)F bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: freturn
      // 51: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 54: athrow
      // 55: aload 0
      // 56: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$KolTV6AvVb5Z2tQirOOqtIPy3rMLEGB0iRxny6JBGRTV3v5jxNjPM9a9Nye2Pj507JTyhl7LOTbjdTKYdkTA9kntWPa42isX8 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 59: ldc2_w 6622930119973905
      // 5c: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: checkcast java/lang/Float
      // 64: ldc2_w 4114776036200123
      // 67: invokedynamic t (Ljava/lang/Object;J)F bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: fstore 2
      // 6d: fload 2
      // 6e: fconst_0
      // 6f: fcmpl
      // 70: ifne 79
      // 73: fconst_0
      // 74: freturn
      // 75: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 78: athrow
      // 79: fload 2
      // 7a: sipush 26640
      // 7d: ldc2_w 1053758389501414780
      // 80: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.b (IJ)I
      // 83: getstatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 86: iload 1
      // 87: isub
      // 88: iadd
      // 89: sipush 5607
      // 8c: ldc2_w 1315685208684081305
      // 8f: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.b (IJ)I
      // 92: iushr
      // 93: sipush 27498
      // 96: ldc2_w 970187181207047702
      // 99: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.b (IJ)I
      // 9c: getstatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 9f: iload 1
      // a0: isub
      // a1: iadd
      // a2: sipush 21258
      // a5: ldc2_w 6351520102540506741
      // a8: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.b (IJ)I
      // ab: ishl
      // ac: ior
      // ad: getstatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // b0: iload 1
      // b1: iadd
      // b2: ixor
      // b3: iload 1
      // b4: isub
      // b5: ldc2_w 4675931677108653
      // b8: invokedynamic A (IJ)I bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: getstatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // c0: ixor
      // c1: ldc2_w 5218760895253955
      // c4: invokedynamic A (IJ)F bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: ldc2_w 4421323014808508
      // cc: invokedynamic A (FFJ)F bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d1: freturn
   }

   public boolean m$$vH92i4ZhKWclFDskBRvO0mUNeKPQBhAJJB4ZRu28MJupyeizOClWDVYi1TE9OaNRdbx8JvDTHuSXEHwvM0qSSWCcJVwwYjKYP(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ldc2_w 4864369912843647
      // 04: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09: ifeq 35
      // 0c: aload 0
      // 0d: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$nPgw3Cm70tQfq5inGcFs85x9N9Lrc86xIAlYiIHIdAlPkDfGq0GFTnUulKDJWiCadmWP38mAHdNqwvIf9SkSO2uYqWmofe1hb Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 10: ldc2_w 6622930119973905
      // 13: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18: checkcast java/lang/Boolean
      // 1b: ldc2_w 6918274579133151
      // 1e: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: ifeq 35
      // 26: goto 2d
      // 29: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2c: athrow
      // 2d: bipush 1
      // 2e: goto 36
      // 31: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 34: athrow
      // 35: bipush 0
      // 36: ireturn
   }

   public boolean m$$3iTd7NIqbrZUVQa0VjZWy5HXwLwpjvrC0YKJjtBCndj0FFtE2AWephh7PKhvhdm1w8joIdXYL2JBvaqtJsfkU8THz5IxFRhb1(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ldc2_w 4864369912843647
      // 04: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09: ifeq 56
      // 0c: aload 0
      // 0d: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$Yiyh81uksMws9HnlPDoNpKXOs07LpFG4W8VajgjRiXuqwVIX0YplVIchqSTOdKY72OUapo9McEQNcRCBNcl7oLQ7Wd52nB86K Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 10: ldc2_w 6622930119973905
      // 13: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18: checkcast java/lang/Boolean
      // 1b: ldc2_w 6918274579133151
      // 1e: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: ifeq 56
      // 26: goto 2d
      // 29: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2c: athrow
      // 2d: aload 0
      // 2e: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$XwZ3cfCfzYDY6RhTTMq15kec2n7jLxxciiQYvngOZYt6GKQAcTp11RDTF6uQHPiE62Nv6dfaxQJe8H11FV66KIfuAKw2a6FMs Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 31: ldc2_w 6622930119973905
      // 34: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: checkcast java/lang/Boolean
      // 3c: ldc2_w 6918274579133151
      // 3f: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: ifeq 56
      // 47: goto 4e
      // 4a: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4d: athrow
      // 4e: bipush 1
      // 4f: goto 57
      // 52: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 55: athrow
      // 56: bipush 0
      // 57: ireturn
   }

   public boolean m$$RTC62XVhqw1KkUj7jdwfx1CGu9l56xG0s3smzAbemPTos8feVIIe5RCmBJB2dEazz1HyQ92PIi6DKz0GqiL9yjlwRxpCL9WpB(Entity var1, int var2) {
      return f<"t">(this, f<"t">(var1, 6529251474561545L), 6758904150127788L);
   }

   public float m$$vmT7k0MWDRXjMriNX6IaDN65AvjzfJj4kvtEJE5uCDB7qwZ8OnjrfoaHufObEe1a4MiQY9eJDLdqzlk2lQZSWUBXj70bnqEB7(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ldc2_w 4864369912843647
      // 04: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09: ifeq 4d
      // 0c: aload 0
      // 0d: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$q8iRgPuX9FUu5OZSyOsiDcSjtgCweC22zLLwwjHoVObb9GE0a16Ur4gOEHwuJhB9RxuGHDuHj8XCtoiJQ3bawaxOrUZajgvnx Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 10: ldc2_w 6622930119973905
      // 13: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18: checkcast java/lang/Boolean
      // 1b: ldc2_w 6918274579133151
      // 1e: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: ifeq 4d
      // 26: goto 2d
      // 29: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2c: athrow
      // 2d: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$JtS6y3OKtFrQBGPhp1gae1DLvN1o1q0CdA2l8YvkOM7MOgIwqYlQCSkJtW7xplPv6MutK1dKT8LRXJ59kItBpnJbycC0MEz7C Lme/mioclient/m$$bKvYSCMB2xLm5a3SyAUQBdb3esV2gUrZXuh7tJYmyQBIi0PFMYyU2HgfLQM4xUgyFQtWOdSNY84aj1XD660ZZV3NK5ImvNRC5;
      // 30: getfield me/mioclient/m$$bKvYSCMB2xLm5a3SyAUQBdb3esV2gUrZXuh7tJYmyQBIi0PFMYyU2HgfLQM4xUgyFQtWOdSNY84aj1XD660ZZV3NK5ImvNRC5.m$$a3qcWmacuu2a0vwsi4RmEzyQiHzp11joDO1Au10HYlzWmTi190jlMmGksXtwEoS0Xwa30eShEpoVX5zKeDnZ5HRhYLkYky0Pt Z
      // 33: ifne 4d
      // 36: goto 3d
      // 39: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 3c: athrow
      // 3d: getstatic me/mioclient/m$$92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$JtS6y3OKtFrQBGPhp1gae1DLvN1o1q0CdA2l8YvkOM7MOgIwqYlQCSkJtW7xplPv6MutK1dKT8LRXJ59kItBpnJbycC0MEz7C Lme/mioclient/m$$bKvYSCMB2xLm5a3SyAUQBdb3esV2gUrZXuh7tJYmyQBIi0PFMYyU2HgfLQM4xUgyFQtWOdSNY84aj1XD660ZZV3NK5ImvNRC5;
      // 40: getfield me/mioclient/m$$bKvYSCMB2xLm5a3SyAUQBdb3esV2gUrZXuh7tJYmyQBIi0PFMYyU2HgfLQM4xUgyFQtWOdSNY84aj1XD660ZZV3NK5ImvNRC5.m$$t6r5e459YdHSKou37sKtFxdaKJ4fGbp9wJye0396BfxiqjkP4lK33z9yJZBEdhYBe2CvwTq65iocuMeWSUkr5rZ6FqTr4IqR9 Z
      // 43: ifeq 75
      // 46: goto 4d
      // 49: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 4c: athrow
      // 4d: sipush 1482
      // 50: ldc2_w 4782940238362190003
      // 53: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.b (IJ)I
      // 56: iload 1
      // 57: bipush 4
      // 58: iushr
      // 59: ixor
      // 5a: getstatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 5d: bipush -1
      // 5e: ixor
      // 5f: bipush 2
      // 60: ishl
      // 61: isub
      // 62: getstatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // 65: iload 1
      // 66: iand
      // 67: ixor
      // 68: ldc2_w 5218760895253955
      // 6b: invokedynamic A (IJ)F bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: freturn
      // 71: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 74: athrow
      // 75: aload 0
      // 76: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$CeRY27gJj2p9mGzZGPbHC9Wbp7j4YezMPOdmkA9wJoz8MwhCGG7TIS99oxTfzvk1NuhDtqIRGrBmffza0OqGW4zya58lSLxqP Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 79: ldc2_w 6622930119973905
      // 7c: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: checkcast java/lang/Float
      // 84: ldc2_w 4114776036200123
      // 87: invokedynamic t (Ljava/lang/Object;J)F bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: fstore 2
      // 8d: fload 2
      // 8e: fconst_0
      // 8f: fcmpl
      // 90: ifne 99
      // 93: fconst_0
      // 94: freturn
      // 95: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 98: athrow
      // 99: fload 2
      // 9a: sipush 19006
      // 9d: ldc2_w 7263245273881341805
      // a0: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.b (IJ)I
      // a3: getstatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // a6: bipush 1
      // a7: ishl
      // a8: ixor
      // a9: iload 1
      // aa: iadd
      // ab: sipush 23134
      // ae: ldc2_w 1468735493290229518
      // b1: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.b (IJ)I
      // b4: iushr
      // b5: sipush 25536
      // b8: ldc2_w 3646444449251575428
      // bb: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.b (IJ)I
      // be: getstatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // c1: bipush 1
      // c2: ishl
      // c3: ixor
      // c4: iload 1
      // c5: iadd
      // c6: sipush 15851
      // c9: ldc2_w 5122106586917378208
      // cc: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.b (IJ)I
      // cf: ishl
      // d0: ior
      // d1: iload 1
      // d2: bipush 4
      // d3: iushr
      // d4: ixor
      // d5: getstatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 I
      // d8: isub
      // d9: ldc2_w 5218760895253955
      // dc: invokedynamic A (IJ)F bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e1: ldc2_w 4421323014808508
      // e4: invokedynamic A (FFJ)F bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e9: freturn
   }

   public boolean m$$TdOLoj1tMyuVfco7bU1q9mdFuRbGZMriVhPgEPdql13meCyVJKhWC4E5uz2ApRFZtH6VZj0pcYJ6m3pbPJJqgBFiBcHwy6kSu(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ldc2_w 4864369912843647
      // 04: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09: ifeq 43
      // 0c: aload 0
      // 0d: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$TAOz53NWiMz9IZFtTwKVI6S62tGtWRmaEFrckWc3TBUIBgMimo28KPoWQEZKoYJt2RTMaLGwaeFLcwNAOIPNWWQZ3NXZ7Hh8x Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 10: ldc2_w 6622930119973905
      // 13: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18: checkcast java/lang/Boolean
      // 1b: ldc2_w 6918274579133151
      // 1e: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: ifeq 43
      // 26: goto 2d
      // 29: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2c: athrow
      // 2d: aload 0
      // 2e: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$cYzffqpD9EiIMvkzhXUpzR9ohLv64UkN9qCGeMRzl2AEzSnbuL7c347p78C6qYHR6p3rNclUF8bKv3c0cMQDp2y3YGtgSM9VM Z
      // 31: ifeq 43
      // 34: goto 3b
      // 37: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 3a: athrow
      // 3b: bipush 1
      // 3c: goto 44
      // 3f: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 42: athrow
      // 43: bipush 0
      // 44: ireturn
   }

   public boolean m$$6mMlXYdnHLQ9YHIKkDeSauCICYLAgR1LidujHLDK6n9Vg4IPECd9JPOXmfnIvIGB62FlrCfepYBstO3VoGQLyFMc5ihmXqYf3(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ldc2_w 4864369912843647
      // 04: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09: ifeq 35
      // 0c: aload 0
      // 0d: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$ugXe1ylMqhjGNMeCkczhvvPOVAf7z1IgOMYGe3SCfIGbQNoyB7l5H7A7T03Xz51MMfNKOzxVIYT3vnVoiZX5uYASPiFh6tHL8 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 10: ldc2_w 6622930119973905
      // 13: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18: checkcast java/lang/Boolean
      // 1b: ldc2_w 6918274579133151
      // 1e: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: ifeq 35
      // 26: goto 2d
      // 29: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2c: athrow
      // 2d: bipush 1
      // 2e: goto 36
      // 31: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 34: athrow
      // 35: bipush 0
      // 36: ireturn
   }

   public boolean m$$yp7iZnx7E3XH20JF3j5YOzOGlG6MJvIXU69n5JmdYEmmc9wC0hxGBLZ3fyMFoxbpqSchermwQWz1NPCKMicLqiWI3LUac21Vd(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ldc2_w 4864369912843647
      // 04: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09: ifeq 35
      // 0c: aload 0
      // 0d: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$6qvJcT0ZIGmjWjOHKQvePHa06dhZoAr8lvM6IkA6ZEkdzd7shhdzn2F88QE0kB5WdIaWm7gFtgcEXIozUReaZjgDaEV3uQ73P Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 10: ldc2_w 6622930119973905
      // 13: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18: checkcast java/lang/Boolean
      // 1b: ldc2_w 6918274579133151
      // 1e: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: ifeq 35
      // 26: goto 2d
      // 29: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2c: athrow
      // 2d: bipush 1
      // 2e: goto 36
      // 31: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 34: athrow
      // 35: bipush 0
      // 36: ireturn
   }

   public static String m$$QberF3VvoDhOeMZtoeH0CNZlKiGeCjepGZwmjTzgKD4sLeNBIFs9hTzwYuj7Tx9J12SivTGiVzaMczfAZ7rrgDSChQxSGEk9q(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-22, -85, 45, -28, -17, 87, -29, 58, 11};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 9];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public void m$$CSJGNKCrUvkmEPq1baLUnLXMUhcqVC6QXzwIg0kfei6dNRJeXrm6CvjxZWCSERjUIdBO66eNXHDRypHTSxiQtNUD3dO9dtKTQ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ldc2_w 4348558032197779
      // 04: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09: ifne 2d
      // 0c: aload 0
      // 0d: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$2qtVsketLo90DXXCFP7Z3hqai6OT2URIMtj4cgBTcFjdIP3yJ2A3EbpB6XqBjL0NBYlMkBqbtd0NScj2Fx4FFRCAHrFOof7L3 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 10: ldc2_w 6622930119973905
      // 13: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18: checkcast java/lang/Boolean
      // 1b: ldc2_w 6918274579133151
      // 1e: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: ifne 32
      // 26: goto 2d
      // 29: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 2c: athrow
      // 2d: return
      // 2e: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 31: athrow
      // 32: new it/unimi/dsi/fastutil/ints/IntOpenHashSet
      // 35: dup
      // 36: invokespecial it/unimi/dsi/fastutil/ints/IntOpenHashSet.<init> ()V
      // 39: astore 1
      // 3a: bipush 0
      // 3b: istore 2
      // 3c: getstatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 3f: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 42: ldc2_w 5572653929951329
      // 45: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Iterable; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w 5549157749266286
      // 4d: invokedynamic t (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: astore 3
      // 53: aload 3
      // 54: ldc2_w 6193177029620624
      // 57: invokedynamic t (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: ifeq c0
      // 5f: aload 3
      // 60: ldc2_w 5114187875760868
      // 63: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: checkcast net/minecraft/entity/Entity
      // 6b: astore 4
      // 6d: aload 4
      // 6f: instanceof net/minecraft/entity/ItemEntity
      // 72: ifeq bd
      // 75: iload 2
      // 76: iinc 2 1
      // 79: aload 0
      // 7a: getfield me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$6uFG9s54CchgJFR3Oh1whOz3N3VCUfsofA3g50V9XTnY9zciFNUN7pskoUqxzrcI5n0QJffN1QCK3wctgc07CCnyFPtsfhLLH Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 7d: ldc2_w 6622930119973905
      // 80: invokedynamic t (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: checkcast java/lang/Integer
      // 88: ldc2_w 5679296929912569
      // 8b: invokedynamic t (Ljava/lang/Object;J)I bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: if_icmplt bd
      // 93: goto 9a
      // 96: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 99: athrow
      // 9a: aload 1
      // 9b: aload 4
      // 9d: ldc2_w 5054736239931548
      // a0: invokedynamic t (Ljava/lang/Object;J)I bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: ldc2_w 5866210370093710
      // a8: invokedynamic A (IJ)Ljava/lang/Integer; bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: ldc2_w 6163105040919519
      // b0: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: pop
      // b6: goto bd
      // b9: invokestatic me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // bc: athrow
      // bd: goto 53
      // c0: aload 1
      // c1: invokedynamic accept ()Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.m$$usnzfPeWGy6iAn1uPJLR6UgsJVhf38ORt1lPLe11bmnTdwQdPcmX3d47CHJiqfOhVCdu73R8QDlxYkQQkQDkuxD5AsqWq6mRg (Ljava/lang/Integer;)V, (Ljava/lang/Integer;)V ]
      // c6: ldc2_w 5750039364777217
      // c9: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$L6oCxohTw3BvQ5RgtUJE4xR3AMMyNFK4rUsWUp8GROKI7f5fWToF1rrT0JkcwuZ867kZLUt8KUgh0w33g8oOS17bLchYziWTG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: return
   }

   public float m$$wK20vt7lib6X4QXpPNYokVs6bL87PhV6BypnsmV71xcQeejSIovO5l8dVkSxOW8kcSyG8X9hsvxZaRT1mTrnijgOIFcwGmcTv(int var1) {
      try {
         if (!f<"t">(this, 4864369912843647L)) {
            return f<"A">(
               (
                        b(31264, 5521864603928846173L)
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & var1
                     )
                     - (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           ^ var1
                     )
                  ^ (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        | var1
                  ),
               5218760895253955L
            );
         }
      } catch (InvalidIdentifierException var2) {
         throw a(var2);
      }

      return this.m$$1z4BxWs2fYEbIB6MPq9U6SxvqElDQrrQT1p5XfSCozFISL98jlkvWSU8vwH1whEy7OX3xpDrV9PmqecE2W0bs1RdFy0sABgV4;
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62
   public void m$$iPAY2r3aKrJLeD27TI8TDYnGAi0X9Y9uzuzEd8V4HE8fBXaIQqMiDq3A6jLBAgwK76X2ThJIe0IHHwk2vCWJO9eEinoP0dGZN(
      m$$1j6Lftoh5VGhPR9gx8QueXPF6GC77KO8g8SpN8AQ0FPNI9fg7lXpPpbFSRbK41YvwoEWSA0UuegIqobPw1LKiGwGSANuSkSGo$m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk var1
   ) {
      this.m$$cYzffqpD9EiIMvkzhXUpzR9ohLv64UkN9qCGeMRzl2AEzSnbuL7c347p78C6qYHR6p3rNclUF8bKv3c0cMQDp2y3YGtgSM9VM = false;
   }
}
