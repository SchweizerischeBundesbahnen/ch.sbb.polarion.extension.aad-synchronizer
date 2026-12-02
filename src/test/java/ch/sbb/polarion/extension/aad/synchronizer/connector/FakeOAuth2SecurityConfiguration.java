package ch.sbb.polarion.extension.aad.synchronizer.connector;

import com.polarion.core.config.IAuthProfileMappingConfiguration;
import com.polarion.core.config.ICreateAccountConfiguration;
import com.polarion.core.config.ILoginProviderViewConfiguration;
import com.polarion.core.config.IOAuth2SecurityConfiguration;
import com.polarion.core.config.ISsoGroupsConfiguration;
import com.polarion.core.config.ISsoRolesConfiguration;
import com.polarion.core.config.auth.FetchableGroupNamePath;
import com.polarion.core.config.auth.FetchableRoleNamePath;
import com.polarion.core.config.auth.xml.Entitlements;
import com.polarion.core.config.auth.xml.TokenExchangeParameters;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class FakeOAuth2SecurityConfiguration implements IOAuth2SecurityConfiguration {

    private final String mappingId;
    private final String mappingName;
    private final String mappingEmail;

    public FakeOAuth2SecurityConfiguration() {
        this("mailNickname", "displayName", "mail");
    }

    public FakeOAuth2SecurityConfiguration(String mappingId, String mappingName, String mappingEmail) {
        this.mappingId = mappingId;
        this.mappingName = mappingName;
        this.mappingEmail = mappingEmail;
    }

    @Override
    public @NotNull String responseParser() {
        return "";
    }

    @Override
    public @Nullable String authorizeUrl() {
        return null;
    }

    @Override
    public @Nullable String tokenUrl() {
        return "https://login.microsoftonline.com/00000000-0000-0000-0000-000000000000/oauth2/v2.0/token";
    }

    @Override
    public @NotNull String tokenUrlMethod() {
        return "POST";
    }

    @Override
    public @Nullable String userUrl() {
        return null;
    }

    @Override
    public @Nullable String accessKeyInfoUrl() {
        return null;
    }

    @Override
    public @Nullable String introspectionUrl() {
        return null;
    }

    @Override
    public @NotNull List<AuthUsedFor> usedFor() {
        return List.of();
    }

    @Override
    public boolean nonce() {
        return false;
    }

    @Override
    public @Nullable String clientId() {
        return "clientId";
    }

    @Override
    public @Nullable String clientSecret() {
        return "clientSecret";
    }

    @Override
    public @Nullable String clientSecretVaultKey() {
        return null;
    }

    @Override
    public @NotNull String scope() {
        return "https://graph.microsoft.com/.default";
    }

    @Override
    public @Nullable String paramFetchUrl(@NotNull String s) {
        return null;
    }

    @Override
    public @NotNull IAuthProfileMappingConfiguration mapping() {
        return new IAuthProfileMappingConfiguration() {
            @Override
            public @NotNull String id() {
                return mappingId;
            }

            @Override
            public @NotNull String name() {
                return mappingName;
            }

            @Override
            public @NotNull String email() {
                return mappingEmail;
            }

            @Override
            public @Nullable String description() {
                return null;
            }

            @Override
            public @NotNull Map<String, String> customFields() {
                return Map.of();
            }
        };
    }

    @Override
    public @Nullable Entitlements entitlements() {
        return null;
    }

    @Override
    public @Nullable TokenExchangeParameters tokenExchangeParameters() {
        return null;
    }

    @Override
    public int profileRequestConnectionTimeout() {
        return 0;
    }

    @Override
    public boolean isTraceSsoResponsesEnabled() {
        return false;
    }

    @Override
    public boolean forceLdapEsignatures() {
        return false;
    }

    @Override
    public boolean replaceForbiddenCharactersEnabled() {
        return false;
    }

    @Override
    public @NotNull ISsoGroupsConfiguration groupsSynchronization() {
        return new ISsoGroupsConfiguration() {
            @Override
            public boolean isEnabled() {
                return false;
            }

            @Override
            public @NotNull List<FetchableGroupNamePath> mapping() {
                return List.of();
            }

            @Override
            public @NotNull Set<String> excludedGroups() {
                return Set.of();
            }
        };
    }

    @Override
    public @NotNull ISsoRolesConfiguration rolesSynchronization() {
        return new ISsoRolesConfiguration() {
            @Override
            public boolean isEnabled() {
                return false;
            }

            @Override
            public FetchableRoleNamePath mapping() {
                return new FetchableRoleNamePath("");
            }

            @Override
            public Map<String, String> rolesMappings() {
                return Map.of();
            }
        };
    }

    @Override
    public @NotNull String id() {
        return "authenticationProviderId";
    }

    @Override
    public @NotNull ICreateAccountConfiguration autocreate() {
        return null;
    }

    @Override
    public boolean isDefault() {
        return false;
    }

    @Override
    public @NotNull ILoginProviderViewConfiguration view() {
        return null;
    }
}
