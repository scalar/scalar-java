# Scalar Java API

Complete reference of every operation, grouped by resource. See [the README](./README.md) for usage and configuration.

## Contents

- [`Registry`](#registry)
  - [List all API Documents](#list-all-api-documents)
  - [List API Documents in a namespace](#list-api-documents-in-a-namespace)
  - [Create API Document](#create-api-document)
  - [Update API Document metadata](#update-api-document-metadata)
  - [Delete API Document](#delete-api-document)
  - [Get API Document](#get-api-document)
  - [Update API Document version](#update-api-document-version)
  - [Delete API Document version](#delete-api-document-version)
  - [Get API Document version metadata](#get-api-document-version-metadata)
  - [Create API Document version](#create-api-document-version)
  - [Add access group](#add-access-group)
  - [Remove access group](#remove-access-group)
- [`Schemas`](#schemas)
  - [List all shared components](#list-all-shared-components)
  - [Create a shared component](#create-a-shared-component)
  - [Update shared component metadata](#update-shared-component-metadata)
  - [Delete a shared component](#delete-a-shared-component)
  - [`Schemas Version`](#schemas-version)
    - [Get a shared component document](#get-a-shared-component-document)
    - [Delete a shared component version](#delete-a-shared-component-version)
    - [Create a shared component version](#create-a-shared-component-version)
  - [`Schemas AccessGroup`](#schemas-accessgroup)
    - [Add shared component access group](#add-shared-component-access-group)
    - [Remove shared component access group](#remove-shared-component-access-group)
- [`LoginPortals`](#loginportals)
  - [Get a login portal](#get-a-login-portal)
  - [Update portal metadata](#update-portal-metadata)
  - [Delete a login portal](#delete-a-login-portal)
  - [Create a portal](#create-a-portal)
  - [List all portals](#list-all-portals)
- [`AccessGroups`](#accessgroups)
  - [Create an access group](#create-an-access-group)
  - [Get an access group](#get-an-access-group)
  - [Update an access group](#update-an-access-group)
  - [Delete an access group](#delete-an-access-group)
  - [`AccessGroups Domains`](#accessgroups-domains)
    - [Add an allowed email domain](#add-an-allowed-email-domain)
    - [Remove an allowed email domain](#remove-an-allowed-email-domain)
- [`Rules`](#rules)
  - [List all rules](#list-all-rules)
  - [Create a rule](#create-a-rule)
  - [Update rule metadata](#update-rule-metadata)
  - [Delete a rule](#delete-a-rule)
  - [Get a rule](#get-a-rule)
  - [Add rule access group](#add-rule-access-group)
  - [Remove rule access group](#remove-rule-access-group)
- [`Themes`](#themes)
  - [List all themes](#list-all-themes)
  - [Create a theme](#create-a-theme)
  - [Update theme metadata](#update-theme-metadata)
  - [Update theme document](#update-theme-document)
  - [Delete a theme](#delete-a-theme)
  - [Get a theme](#get-a-theme)
- [`Teams`](#teams)
  - [List teams](#list-teams)
  - [`Teams Members`](#teams-members)
    - [List team members](#list-team-members)
    - [Change a member role](#change-a-member-role)
    - [Remove a member](#remove-a-member)
  - [`Teams Invites`](#teams-invites)
    - [Invite a member](#invite-a-member)
    - [Resend an invite](#resend-an-invite)
    - [Cancel an invite](#cancel-an-invite)
- [`ScalarDocs`](#scalardocs)
  - [List all projects](#list-all-projects)
  - [Create a project](#create-a-project)
  - [Publish a project](#publish-a-project)
  - [List all docs projects](#list-all-docs-projects)
  - [Create a docs project](#create-a-docs-project)
  - [Get a docs project](#get-a-docs-project)
  - [Update a docs project](#update-a-docs-project)
  - [Delete a docs project](#delete-a-docs-project)
  - [Publish a docs project](#publish-a-docs-project)
  - [Read the site config](#read-the-site-config)
  - [Write the site config](#write-the-site-config)
  - [Get the site domains](#get-the-site-domains)
  - [Check domain DNS](#check-domain-dns)
- [`Namespaces`](#namespaces)
  - [List namespaces](#list-namespaces)
- [`Authentication`](#authentication)
  - [Exchange token](#exchange-token)
  - [Get current user](#get-current-user)
- [`Sdks`](#sdks)
  - [List all SDKs](#list-all-sdks)
  - [Create an SDK](#create-an-sdk)
  - [Get an SDK](#get-an-sdk)
  - [Update an SDK](#update-an-sdk)
  - [Delete an SDK](#delete-an-sdk)
  - [Build an SDK](#build-an-sdk)
  - [`Sdks Versions`](#sdks-versions)
    - [Create an SDK version](#create-an-sdk-version)
    - [Delete an SDK version](#delete-an-sdk-version)
  - [`Sdks Repositories`](#sdks-repositories)
    - [Link a repository](#link-a-repository)
    - [Unlink a repository](#unlink-a-repository)
    - [Update publishing settings](#update-publishing-settings)
- [`Mcp`](#mcp)
  - [`Mcp Servers`](#mcp-servers)
    - [List all MCP servers](#list-all-mcp-servers)
    - [Create an MCP server](#create-an-mcp-server)

## Setup

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();
```

## `Registry`

Registry

### List all API Documents

List all API documents across every namespace the caller can access.

| Direction | Type |
| --- | --- |
| Request | [`RegistryListAllApiDocumentsParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/registry/RegistryListAllApiDocumentsParams.kt) |
| Response | [`List<ApiDocument>`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/registry/ApiDocument.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.registry.RegistryListAllApiDocumentsParams;
import java.util.List;
import com.scalar.api.models.registry.ApiDocument;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

List<ApiDocument> registry = client.registry().listAllApiDocuments();

System.out.println(registry);
```

### List API Documents in a namespace

List API documents in a namespace.

| Direction | Type |
| --- | --- |
| Request | [`RegistryListApiDocumentsParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/registry/RegistryListApiDocumentsParams.kt) |
| Response | [`List<ApiDocument>`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/registry/ApiDocument.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.registry.RegistryListApiDocumentsParams;
import java.util.List;
import com.scalar.api.models.registry.ApiDocument;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

RegistryListApiDocumentsParams params = RegistryListApiDocumentsParams.builder()
    .namespace("acme")
    .build();
List<ApiDocument> registry = client.registry().listApiDocuments(params);

System.out.println(registry);
```

### Create API Document

Create an API document.

| Direction | Type |
| --- | --- |
| Request | [`RegistryCreateApiDocumentParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/registry/RegistryCreateApiDocumentParams.kt) |
| Response | [`RegistryCreateApiDocumentResponse`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/registry/RegistryCreateApiDocumentResponse.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.registry.RegistryCreateApiDocumentParams;
import com.scalar.api.models.registry.RegistryCreateApiDocumentResponse;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

RegistryCreateApiDocumentParams params = RegistryCreateApiDocumentParams.builder()
    .namespace("acme")
    .title("Acme API")
    .version("1.2.0")
    .slug("acme-api")
    .document("{\"openapi\":\"3.1.0\",\"info\":{\"title\":\"Acme API\",\"version\":\"1.2.0\"},\"paths\":{}}")
    .build();
RegistryCreateApiDocumentResponse registry = client.registry().createApiDocument(params);

System.out.println(registry);
```

### Update API Document metadata

Update metadata for an API document.

| Direction | Type |
| --- | --- |
| Request | [`RegistryUpdateApiDocumentParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/registry/RegistryUpdateApiDocumentParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.registry.RegistryUpdateApiDocumentParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

RegistryUpdateApiDocumentParams params = RegistryUpdateApiDocumentParams.builder()
    .namespace("acme")
    .slug("acme-api")
    .build();
Object registry = client.registry().updateApiDocument(params);

System.out.println(registry);
```

### Delete API Document

Delete an API document and all versions.

| Direction | Type |
| --- | --- |
| Request | [`RegistryDeleteApiDocumentParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/registry/RegistryDeleteApiDocumentParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.registry.RegistryDeleteApiDocumentParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

RegistryDeleteApiDocumentParams params = RegistryDeleteApiDocumentParams.builder()
    .namespace("acme")
    .slug("acme-api")
    .build();
Object registry = client.registry().deleteApiDocument(params);

System.out.println(registry);
```

### Get API Document

Get a specific API document version.

| Direction | Type |
| --- | --- |
| Request | [`RegistryRetrieveApiDocumentVersionParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/registry/RegistryRetrieveApiDocumentVersionParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.registry.RegistryRetrieveApiDocumentVersionParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

RegistryRetrieveApiDocumentVersionParams params = RegistryRetrieveApiDocumentVersionParams.builder()
    .namespace("acme")
    .slug("acme-api")
    .semver("1.2.0")
    .build();
String registry = client.registry().retrieveApiDocumentVersion(params);

System.out.println(registry);
```

### Update API Document version

Update the registry file content for an API document version.

| Direction | Type |
| --- | --- |
| Request | [`RegistryUpdateApiDocumentVersionParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/registry/RegistryUpdateApiDocumentVersionParams.kt) |
| Response | [`RegistryUpdateApiDocumentVersionResponse`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/registry/RegistryUpdateApiDocumentVersionResponse.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.registry.RegistryUpdateApiDocumentVersionParams;
import com.scalar.api.models.registry.RegistryUpdateApiDocumentVersionResponse;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

RegistryUpdateApiDocumentVersionParams params = RegistryUpdateApiDocumentVersionParams.builder()
    .namespace("acme")
    .slug("acme-api")
    .semver("1.2.0")
    .document("{\"openapi\":\"3.1.0\",\"info\":{\"title\":\"Acme API\",\"version\":\"1.2.0\"},\"paths\":{}}")
    .build();
RegistryUpdateApiDocumentVersionResponse registry = client.registry().updateApiDocumentVersion(params);

System.out.println(registry);
```

### Delete API Document version

Delete a specific API document version.

| Direction | Type |
| --- | --- |
| Request | [`RegistryDeleteApiDocumentVersionParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/registry/RegistryDeleteApiDocumentVersionParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.registry.RegistryDeleteApiDocumentVersionParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

RegistryDeleteApiDocumentVersionParams params = RegistryDeleteApiDocumentVersionParams.builder()
    .namespace("acme")
    .slug("acme-api")
    .semver("1.2.0")
    .build();
Object registry = client.registry().deleteApiDocumentVersion(params);

System.out.println(registry);
```

### Get API Document version metadata

Get metadata (uid, content shas, version sha, tags) for a specific API document version.

| Direction | Type |
| --- | --- |
| Request | [`RegistryListApiDocumentVersionMetadataParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/registry/RegistryListApiDocumentVersionMetadataParams.kt) |
| Response | [`ManagedDocVersion`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/ManagedDocVersion.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.registry.RegistryListApiDocumentVersionMetadataParams;
import com.scalar.api.models.ManagedDocVersion;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

RegistryListApiDocumentVersionMetadataParams params = RegistryListApiDocumentVersionMetadataParams.builder()
    .namespace("acme")
    .slug("acme-api")
    .semver("1.2.0")
    .build();
ManagedDocVersion registry = client.registry().listApiDocumentVersionMetadata(params);

System.out.println(registry);
```

### Create API Document version

Create a new API document version.

| Direction | Type |
| --- | --- |
| Request | [`RegistryCreateApiDocumentVersionParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/registry/RegistryCreateApiDocumentVersionParams.kt) |
| Response | [`ManagedDocVersion`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/ManagedDocVersion.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.registry.RegistryCreateApiDocumentVersionParams;
import com.scalar.api.models.ManagedDocVersion;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

RegistryCreateApiDocumentVersionParams params = RegistryCreateApiDocumentVersionParams.builder()
    .namespace("acme")
    .slug("acme-api")
    .version("1.2.0")
    .document("{\"openapi\":\"3.1.0\",\"info\":{\"title\":\"Acme API\",\"version\":\"1.2.0\"},\"paths\":{}}")
    .build();
ManagedDocVersion registry = client.registry().createApiDocumentVersion(params);

System.out.println(registry);
```

### Add access group

Add an access group to an API document.

| Direction | Type |
| --- | --- |
| Request | [`RegistryCreateApiDocumentAccessGroupParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/registry/RegistryCreateApiDocumentAccessGroupParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.registry.RegistryCreateApiDocumentAccessGroupParams;
import com.scalar.api.models.registry.AccessGroup;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

RegistryCreateApiDocumentAccessGroupParams params = RegistryCreateApiDocumentAccessGroupParams.builder()
    .namespace("acme")
    .slug("acme-api")
    .accessGroup(AccessGroup.builder()
    .accessGroupSlug("acme-api")
    .build())
    .build();
Object registry = client.registry().createApiDocumentAccessGroup(params);

System.out.println(registry);
```

### Remove access group

Remove an access group from an API document.

| Direction | Type |
| --- | --- |
| Request | [`RegistryDeleteApiDocumentAccessGroupParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/registry/RegistryDeleteApiDocumentAccessGroupParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.registry.RegistryDeleteApiDocumentAccessGroupParams;
import com.scalar.api.models.registry.AccessGroup;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

RegistryDeleteApiDocumentAccessGroupParams params = RegistryDeleteApiDocumentAccessGroupParams.builder()
    .namespace("acme")
    .slug("acme-api")
    .accessGroup(AccessGroup.builder()
    .accessGroupSlug("acme-api")
    .build())
    .build();
Object registry = client.registry().deleteApiDocumentAccessGroup(params);

System.out.println(registry);
```

## `Schemas`

Schemas

### List all shared components

List schemas in a namespace.

| Direction | Type |
| --- | --- |
| Request | [`SchemaListParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/schemas/SchemaListParams.kt) |
| Response | [`List<Schema>`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/schemas/Schema.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.schemas.SchemaListParams;
import java.util.List;
import com.scalar.api.models.schemas.Schema;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

SchemaListParams params = SchemaListParams.builder()
    .namespace("acme")
    .build();
List<Schema> schema = client.schemas().list(params);

System.out.println(schema);
```

### Create a shared component

Create a schema in a namespace.

| Direction | Type |
| --- | --- |
| Request | [`SchemaCreateParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/schemas/SchemaCreateParams.kt) |
| Response | [`Uid`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/Uid.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.schemas.SchemaCreateParams;
import com.scalar.api.models.Uid;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

SchemaCreateParams params = SchemaCreateParams.builder()
    .namespace("acme")
    .title("Customer")
    .version("1.2.0")
    .slug("customer")
    .document("{\"type\":\"object\",\"properties\":{\"name\":{\"type\":\"string\",\"examples\":[\"Acme\"]}}}")
    .build();
Uid schema = client.schemas().create(params);

System.out.println(schema);
```

### Update shared component metadata

Update schema metadata.

| Direction | Type |
| --- | --- |
| Request | [`SchemaUpdateParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/schemas/SchemaUpdateParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.schemas.SchemaUpdateParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

SchemaUpdateParams params = SchemaUpdateParams.builder()
    .namespace("acme")
    .slug("customer")
    .build();
Object schema = client.schemas().update(params);

System.out.println(schema);
```

### Delete a shared component

Delete a schema and all related versions.

| Direction | Type |
| --- | --- |
| Request | [`SchemaDeleteParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/schemas/SchemaDeleteParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.schemas.SchemaDeleteParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

SchemaDeleteParams params = SchemaDeleteParams.builder()
    .namespace("acme")
    .slug("customer")
    .build();
Object schema = client.schemas().delete(params);

System.out.println(schema);
```

### `Schemas Version`

Schemas

#### Get a shared component document

Get a specific schema version document.

| Direction | Type |
| --- | --- |
| Request | [`VersionRetrieveParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/schemas/version/VersionRetrieveParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.schemas.version.VersionRetrieveParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

VersionRetrieveParams params = VersionRetrieveParams.builder()
    .namespace("acme")
    .slug("customer")
    .semver("1.2.0")
    .build();
String version = client.schemas().version().retrieve(params);

System.out.println(version);
```

#### Delete a shared component version

Delete a schema version.

| Direction | Type |
| --- | --- |
| Request | [`VersionDeleteParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/schemas/version/VersionDeleteParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.schemas.version.VersionDeleteParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

VersionDeleteParams params = VersionDeleteParams.builder()
    .namespace("acme")
    .slug("customer")
    .semver("1.2.0")
    .build();
Object version = client.schemas().version().delete(params);

System.out.println(version);
```

#### Create a shared component version

Create a schema version.

| Direction | Type |
| --- | --- |
| Request | [`VersionCreateParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/schemas/version/VersionCreateParams.kt) |
| Response | [`VersionCreateResponse`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/schemas/version/VersionCreateResponse.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.schemas.version.VersionCreateParams;
import com.scalar.api.models.schemas.version.VersionCreateResponse;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

VersionCreateParams params = VersionCreateParams.builder()
    .namespace("acme")
    .slug("customer")
    .version("1.2.0")
    .document("{\"type\":\"object\",\"properties\":{\"name\":{\"type\":\"string\",\"examples\":[\"Acme\"]}}}")
    .build();
VersionCreateResponse version = client.schemas().version().create(params);

System.out.println(version);
```

### `Schemas AccessGroup`

Schemas

#### Add shared component access group

Add an access group to a schema.

| Direction | Type |
| --- | --- |
| Request | [`AccessGroupCreateParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/schemas/accessgroup/AccessGroupCreateParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.schemas.accessgroup.AccessGroupCreateParams;
import com.scalar.api.models.registry.AccessGroup;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

AccessGroupCreateParams params = AccessGroupCreateParams.builder()
    .namespace("acme")
    .slug("customer")
    .accessGroup(AccessGroup.builder()
    .accessGroupSlug("acme-api")
    .build())
    .build();
Object accessGroup = client.schemas().accessGroup().create(params);

System.out.println(accessGroup);
```

#### Remove shared component access group

Remove an access group from a schema.

| Direction | Type |
| --- | --- |
| Request | [`AccessGroupDeleteParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/schemas/accessgroup/AccessGroupDeleteParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.schemas.accessgroup.AccessGroupDeleteParams;
import com.scalar.api.models.registry.AccessGroup;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

AccessGroupDeleteParams params = AccessGroupDeleteParams.builder()
    .namespace("acme")
    .slug("customer")
    .accessGroup(AccessGroup.builder()
    .accessGroupSlug("acme-api")
    .build())
    .build();
Object accessGroup = client.schemas().accessGroup().delete(params);

System.out.println(accessGroup);
```

## `LoginPortals`

Login Portals

### Get a login portal

Get a login portal by slug.

| Direction | Type |
| --- | --- |
| Request | [`LoginPortalRetrieveParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/loginportals/LoginPortalRetrieveParams.kt) |
| Response | [`LoginPortalRetrieveResponse`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/loginportals/LoginPortalRetrieveResponse.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.loginportals.LoginPortalRetrieveParams;
import com.scalar.api.models.loginportals.LoginPortalRetrieveResponse;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

LoginPortalRetrieveParams params = LoginPortalRetrieveParams.builder()
    .slug("acme-login")
    .build();
LoginPortalRetrieveResponse loginPortal = client.loginPortals().retrieve(params);

System.out.println(loginPortal);
```

### Update portal metadata

Update metadata for a login portal.

| Direction | Type |
| --- | --- |
| Request | [`LoginPortalUpdateParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/loginportals/LoginPortalUpdateParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.loginportals.LoginPortalUpdateParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

LoginPortalUpdateParams params = LoginPortalUpdateParams.builder()
    .slug("acme-login")
    .build();
Object loginPortal = client.loginPortals().update(params);

System.out.println(loginPortal);
```

### Delete a login portal

Delete a login portal.

| Direction | Type |
| --- | --- |
| Request | [`LoginPortalDeleteParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/loginportals/LoginPortalDeleteParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.loginportals.LoginPortalDeleteParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

LoginPortalDeleteParams params = LoginPortalDeleteParams.builder()
    .slug("acme-login")
    .build();
Object loginPortal = client.loginPortals().delete(params);

System.out.println(loginPortal);
```

### Create a portal

Create a login portal for the current team.

| Direction | Type |
| --- | --- |
| Request | [`LoginPortalCreateParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/loginportals/LoginPortalCreateParams.kt) |
| Response | [`Uid`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/Uid.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.loginportals.LoginPortalCreateParams;
import com.scalar.api.models.loginportals.LoginPortalEmail;
import com.scalar.api.models.loginportals.LoginPortalPage;
import com.scalar.api.models.Uid;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

LoginPortalCreateParams params = LoginPortalCreateParams.builder()
    .title("Acme Private Documentation")
    .slug("acme-login")
    .email(LoginPortalEmail.builder()
    .logo("")
    .logoSize("100")
    .buttonText("Login")
    .message("Click to access private documentation hosted by scalar.com")
    .title("Private Docs")
    .mainColor("#2a2f45")
    .mainBackground("#f6f6f6")
    .cardColor("#2a2f45")
    .cardBackground("#fff")
    .buttonColor("#fff")
    .buttonBackground("#0f0f0f")
    .build())
    .page(LoginPortalPage.builder()
    .title("Scalar Private Docs")
    .description("Login to access your documentation")
    .head("")
    .script("")
    .theme("")
    .companyName("")
    .logo("")
    .logoUrl("")
    .favicon("")
    .termsLink("")
    .privacyLink("")
    .formTitle("Scalar Private Docs")
    .formDescription("Login to access your documentation")
    .formImage("")
    .build())
    .build();
Uid loginPortal = client.loginPortals().create(params);

System.out.println(loginPortal);
```

### List all portals

List all login portals for the current team.

| Direction | Type |
| --- | --- |
| Request | [`LoginPortalListParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/loginportals/LoginPortalListParams.kt) |
| Response | [`List<LoginPortal>`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/loginportals/LoginPortal.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.loginportals.LoginPortalListParams;
import java.util.List;
import com.scalar.api.models.loginportals.LoginPortal;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

List<LoginPortal> loginPortal = client.loginPortals().list();

System.out.println(loginPortal);
```

## `AccessGroups`

Access Groups

### Create an access group

Create a group for the current team. Requires docs edit permission and the access groups billing feature. Domains are exact email domains, without wildcards or implicit subdomain matching.

| Direction | Type |
| --- | --- |
| Request | [`AccessGroupCreateParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/accessgroups/AccessGroupCreateParams.kt) |
| Response | [`AccessGroupCreateResponse`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/accessgroups/AccessGroupCreateResponse.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.accessgroups.AccessGroupCreateParams;
import com.scalar.api.models.accessgroups.AccessGroupCreateResponse;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

AccessGroupCreateResponse accessGroup = client.accessGroups().create();

System.out.println(accessGroup);
```

### Get an access group

Get a group and its email and domain allowlists by slug.

| Direction | Type |
| --- | --- |
| Request | [`AccessGroupRetrieveParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/accessgroups/AccessGroupRetrieveParams.kt) |
| Response | [`AccessGroupRetrieveResponse`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/accessgroups/AccessGroupRetrieveResponse.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.accessgroups.AccessGroupRetrieveParams;
import com.scalar.api.models.accessgroups.AccessGroupRetrieveResponse;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

AccessGroupRetrieveParams params = AccessGroupRetrieveParams.builder()
    .slug("acme-api")
    .build();
AccessGroupRetrieveResponse accessGroup = client.accessGroups().retrieve(params);

System.out.println(accessGroup);
```

### Update an access group

Update group metadata. Requires docs edit permission. After changing the slug, use the new slug in subsequent requests.

| Direction | Type |
| --- | --- |
| Request | [`AccessGroupUpdateParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/accessgroups/AccessGroupUpdateParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.accessgroups.AccessGroupUpdateParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

AccessGroupUpdateParams params = AccessGroupUpdateParams.builder()
    .pathSlug("acme-api")
    .build();
Object accessGroup = client.accessGroups().update(params);

System.out.println(accessGroup);
```

### Delete an access group

Delete a group and remove its project assignments. Requires docs edit permission.

| Direction | Type |
| --- | --- |
| Request | [`AccessGroupDeleteParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/accessgroups/AccessGroupDeleteParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.accessgroups.AccessGroupDeleteParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

AccessGroupDeleteParams params = AccessGroupDeleteParams.builder()
    .slug("acme-api")
    .build();
Object accessGroup = client.accessGroups().delete(params);

System.out.println(accessGroup);
```

### `AccessGroups Domains`

Access Groups

#### Add an allowed email domain

Allow an exact email domain in a group. Requires docs edit permission. A group supports up to 1000 domains.

| Direction | Type |
| --- | --- |
| Request | [`DomainCreateParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/accessgroups/domains/DomainCreateParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.accessgroups.domains.DomainCreateParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

DomainCreateParams params = DomainCreateParams.builder()
    .slug("acme-api")
    .domain("example.com")
    .build();
Object domain = client.accessGroups().domains().create(params);

System.out.println(domain);
```

#### Remove an allowed email domain

Remove an exact email domain from a group. Requires docs edit permission. Other allowed domains and emails are preserved.

| Direction | Type |
| --- | --- |
| Request | [`DomainDeleteParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/accessgroups/domains/DomainDeleteParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.accessgroups.domains.DomainDeleteParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

DomainDeleteParams params = DomainDeleteParams.builder()
    .slug("acme-api")
    .domain("example.com")
    .build();
Object domain = client.accessGroups().domains().delete(params);

System.out.println(domain);
```

## `Rules`

Rules

### List all rules

List all rulesets in a namespace.

| Direction | Type |
| --- | --- |
| Request | [`RuleListRulesetsParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/rules/RuleListRulesetsParams.kt) |
| Response | [`List<Rule>`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/rules/Rule.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.rules.RuleListRulesetsParams;
import java.util.List;
import com.scalar.api.models.rules.Rule;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

RuleListRulesetsParams params = RuleListRulesetsParams.builder()
    .namespace("acme")
    .build();
List<Rule> rule = client.rules().listRulesets(params);

System.out.println(rule);
```

### Create a rule

Create a rule in a namespace.

| Direction | Type |
| --- | --- |
| Request | [`RuleCreateRulesetParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/rules/RuleCreateRulesetParams.kt) |
| Response | [`Uid`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/Uid.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.rules.RuleCreateRulesetParams;
import com.scalar.api.models.Uid;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

RuleCreateRulesetParams params = RuleCreateRulesetParams.builder()
    .namespace("acme")
    .title("Acme API Rules")
    .slug("acme-rules")
    .document("extends: [\"spectral:oas\"]\nrules:\n  info-contact: warn\n")
    .build();
Uid rule = client.rules().createRuleset(params);

System.out.println(rule);
```

### Update rule metadata

Update rule metadata by slug.

| Direction | Type |
| --- | --- |
| Request | [`RuleUpdateRulesetParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/rules/RuleUpdateRulesetParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.rules.RuleUpdateRulesetParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

RuleUpdateRulesetParams params = RuleUpdateRulesetParams.builder()
    .pathNamespace("acme")
    .pathSlug("acme-rules")
    .build();
Object rule = client.rules().updateRuleset(params);

System.out.println(rule);
```

### Delete a rule

Delete a rule by slug.

| Direction | Type |
| --- | --- |
| Request | [`RuleDeleteRulesetParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/rules/RuleDeleteRulesetParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.rules.RuleDeleteRulesetParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

RuleDeleteRulesetParams params = RuleDeleteRulesetParams.builder()
    .namespace("acme")
    .slug("acme-rules")
    .build();
Object rule = client.rules().deleteRuleset(params);

System.out.println(rule);
```

### Get a rule

Get a rule document by slug.

| Direction | Type |
| --- | --- |
| Request | [`RuleRetrieveRulesetDocumentParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/rules/RuleRetrieveRulesetDocumentParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.rules.RuleRetrieveRulesetDocumentParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

RuleRetrieveRulesetDocumentParams params = RuleRetrieveRulesetDocumentParams.builder()
    .namespace("acme")
    .slug("acme-rules")
    .build();
String rule = client.rules().retrieveRulesetDocument(params);

System.out.println(rule);
```

### Add rule access group

Grant an access group to a rule.

| Direction | Type |
| --- | --- |
| Request | [`RuleCreateRulesetAccessGroupParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/rules/RuleCreateRulesetAccessGroupParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.rules.RuleCreateRulesetAccessGroupParams;
import com.scalar.api.models.registry.AccessGroup;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

RuleCreateRulesetAccessGroupParams params = RuleCreateRulesetAccessGroupParams.builder()
    .namespace("acme")
    .slug("acme-rules")
    .accessGroup(AccessGroup.builder()
    .accessGroupSlug("acme-api")
    .build())
    .build();
Object rule = client.rules().createRulesetAccessGroup(params);

System.out.println(rule);
```

### Remove rule access group

Remove an access group from a rule.

| Direction | Type |
| --- | --- |
| Request | [`RuleDeleteRulesetAccessGroupParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/rules/RuleDeleteRulesetAccessGroupParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.rules.RuleDeleteRulesetAccessGroupParams;
import com.scalar.api.models.registry.AccessGroup;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

RuleDeleteRulesetAccessGroupParams params = RuleDeleteRulesetAccessGroupParams.builder()
    .namespace("acme")
    .slug("acme-rules")
    .accessGroup(AccessGroup.builder()
    .accessGroupSlug("acme-api")
    .build())
    .build();
Object rule = client.rules().deleteRulesetAccessGroup(params);

System.out.println(rule);
```

## `Themes`

Themes

### List all themes

List all team themes.

| Direction | Type |
| --- | --- |
| Request | [`ThemeListParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/themes/ThemeListParams.kt) |
| Response | [`List<Theme>`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/themes/Theme.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.themes.ThemeListParams;
import java.util.List;
import com.scalar.api.models.themes.Theme;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

List<Theme> theme = client.themes().list();

System.out.println(theme);
```

### Create a theme

Create a team theme.

| Direction | Type |
| --- | --- |
| Request | [`ThemeCreateParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/themes/ThemeCreateParams.kt) |
| Response | [`Uid`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/Uid.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.themes.ThemeCreateParams;
import com.scalar.api.models.Uid;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

ThemeCreateParams params = ThemeCreateParams.builder()
    .name("Acme Theme")
    .slug("acme-theme")
    .document(":root { --scalar-color-1: #1f2937; }")
    .build();
Uid theme = client.themes().create(params);

System.out.println(theme);
```

### Update theme metadata

Update theme metadata.

| Direction | Type |
| --- | --- |
| Request | [`ThemeUpdateParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/themes/ThemeUpdateParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.themes.ThemeUpdateParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

ThemeUpdateParams params = ThemeUpdateParams.builder()
    .slug("acme-theme")
    .build();
Object theme = client.themes().update(params);

System.out.println(theme);
```

### Update theme document

Replace the theme document.

| Direction | Type |
| --- | --- |
| Request | [`ThemeReplaceDocumentParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/themes/ThemeReplaceDocumentParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.themes.ThemeReplaceDocumentParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

ThemeReplaceDocumentParams params = ThemeReplaceDocumentParams.builder()
    .slug("acme-theme")
    .document(":root { --scalar-color-1: #1f2937; }")
    .build();
Object theme = client.themes().replaceDocument(params);

System.out.println(theme);
```

### Delete a theme

Delete a theme by slug.

| Direction | Type |
| --- | --- |
| Request | [`ThemeDeleteParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/themes/ThemeDeleteParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.themes.ThemeDeleteParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

ThemeDeleteParams params = ThemeDeleteParams.builder()
    .slug("acme-theme")
    .build();
Object theme = client.themes().delete(params);

System.out.println(theme);
```

### Get a theme

Get the theme document by slug.

| Direction | Type |
| --- | --- |
| Request | [`ThemeRetrieveParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/themes/ThemeRetrieveParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.themes.ThemeRetrieveParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

ThemeRetrieveParams params = ThemeRetrieveParams.builder()
    .slug("acme-theme")
    .build();
String theme = client.themes().retrieve(params);

System.out.println(theme);
```

## `Teams`

Teams

### List teams

List all available teams

| Direction | Type |
| --- | --- |
| Request | [`TeamListParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/teams/TeamListParams.kt) |
| Response | [`List<Team>`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/teams/Team.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.teams.TeamListParams;
import java.util.List;
import com.scalar.api.models.teams.Team;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

List<Team> team = client.teams().list();

System.out.println(team);
```

### `Teams Members`

Teams

#### List team members

List the members of the current team, along with the invites still outstanding.

| Direction | Type |
| --- | --- |
| Request | [`MemberListParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/teams/members/MemberListParams.kt) |
| Response | [`MemberListResponse`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/teams/members/MemberListResponse.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.teams.members.MemberListParams;
import com.scalar.api.models.teams.members.MemberListResponse;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

MemberListResponse member = client.teams().members().list();

System.out.println(member);
```

#### Change a member role

Change what a member of the current team is allowed to do.

| Direction | Type |
| --- | --- |
| Request | [`MemberUpdateParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/teams/members/MemberUpdateParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.teams.members.MemberUpdateParams;
import com.scalar.api.models.teams.invites.Role;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

MemberUpdateParams params = MemberUpdateParams.builder()
    .uid("UakgbKJ5m9gl0JDMbcJqL")
    .role(Role.OWNER)
    .build();
Object member = client.teams().members().update(params);

System.out.println(member);
```

#### Remove a member

Remove someone from the current team.

| Direction | Type |
| --- | --- |
| Request | [`MemberDeleteParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/teams/members/MemberDeleteParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.teams.members.MemberDeleteParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

MemberDeleteParams params = MemberDeleteParams.builder()
    .uid("UakgbKJ5m9gl0JDMbcJqL")
    .build();
Object member = client.teams().members().delete(params);

System.out.println(member);
```

### `Teams Invites`

Teams

#### Invite a member

Invite someone to the current team by email.

| Direction | Type |
| --- | --- |
| Request | [`InviteMemberParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/teams/invites/InviteMemberParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.teams.invites.InviteMemberParams;
import com.scalar.api.models.teams.invites.Role;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

InviteMemberParams params = InviteMemberParams.builder()
    .email("alex@example.com")
    .role(Role.OWNER)
    .build();
Object invite = client.teams().invites().member(params);

System.out.println(invite);
```

#### Resend an invite

Send the invite email again.

| Direction | Type |
| --- | --- |
| Request | [`InviteResendParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/teams/invites/InviteResendParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.teams.invites.InviteResendParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

InviteResendParams params = InviteResendParams.builder()
    .uid("UakgbKJ5m9gl0JDMbcJqL")
    .build();
Object invite = client.teams().invites().resend(params);

System.out.println(invite);
```

#### Cancel an invite

Withdraw an invite that has not been accepted.

| Direction | Type |
| --- | --- |
| Request | [`InviteCancelParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/teams/invites/InviteCancelParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.teams.invites.InviteCancelParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

InviteCancelParams params = InviteCancelParams.builder()
    .uid("UakgbKJ5m9gl0JDMbcJqL")
    .build();
Object invite = client.teams().invites().cancel(params);

System.out.println(invite);
```

## `ScalarDocs`

Scalar Docs

### List all projects

List all guide projects.

| Direction | Type |
| --- | --- |
| Request | [`ScalarDocListGuidesParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/scalardocs/ScalarDocListGuidesParams.kt) |
| Response | [`List<GithubProject>`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/scalardocs/GithubProject.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.scalardocs.ScalarDocListGuidesParams;
import java.util.List;
import com.scalar.api.models.scalardocs.GithubProject;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

List<GithubProject> scalarDoc = client.scalarDocs().listGuides();

System.out.println(scalarDoc);
```

### Create a project

Create a guide project.

| Direction | Type |
| --- | --- |
| Request | [`ScalarDocCreateGuideParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/scalardocs/ScalarDocCreateGuideParams.kt) |
| Response | [`ScalarDocCreateGuideResponse`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/scalardocs/ScalarDocCreateGuideResponse.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.scalardocs.ScalarDocCreateGuideParams;
import com.scalar.api.models.scalardocs.ScalarDocCreateGuideResponse;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

ScalarDocCreateGuideParams params = ScalarDocCreateGuideParams.builder()
    .name("Acme Documentation")
    .isPrivate(false)
    .allowedUsers(java.util.Collections.emptyList())
    .allowedDomains(java.util.Collections.emptyList())
    .build();
ScalarDocCreateGuideResponse scalarDoc = client.scalarDocs().createGuide(params);

System.out.println(scalarDoc);
```

### Publish a project

Start a new publish process.

| Direction | Type |
| --- | --- |
| Request | [`ScalarDocPublishGuideParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/scalardocs/ScalarDocPublishGuideParams.kt) |
| Response | [`ScalarDocPublishGuideResponse`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/scalardocs/ScalarDocPublishGuideResponse.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.scalardocs.ScalarDocPublishGuideParams;
import com.scalar.api.models.scalardocs.ScalarDocPublishGuideResponse;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

ScalarDocPublishGuideParams params = ScalarDocPublishGuideParams.builder()
    .slug("acme-docs")
    .build();
ScalarDocPublishGuideResponse scalarDoc = client.scalarDocs().publishGuide(params);

System.out.println(scalarDoc);
```

### List all docs projects

List the docs projects on the team, a page of 50 at a time unless `limit` says otherwise: send the `nextCursor` of a page as `cursor` to get the next one.

| Direction | Type |
| --- | --- |
| Request | [`ScalarDocListProjectsParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/scalardocs/ScalarDocListProjectsParams.kt) |
| Response | [`ScalarDocListProjectsResponse`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/scalardocs/ScalarDocListProjectsResponse.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.scalardocs.ScalarDocListProjectsParams;
import com.scalar.api.models.scalardocs.ScalarDocListProjectsResponse;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

ScalarDocListProjectsResponse scalarDoc = client.scalarDocs().listProjects();

System.out.println(scalarDoc);
```

### Create a docs project

Create a docs project. Omit `provider` to have Scalar host the repository.

| Direction | Type |
| --- | --- |
| Request | [`ScalarDocCreateProjectParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/scalardocs/ScalarDocCreateProjectParams.kt) |
| Response | [`DocsProject`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/scalardocs/DocsProject.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.scalardocs.ScalarDocCreateProjectParams;
import com.scalar.api.models.scalardocs.DocsProject;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

ScalarDocCreateProjectParams params = ScalarDocCreateProjectParams.builder()
    .name("Acme Documentation")
    .provider(ScalarDocCreateProjectParams.Provider.FORGEJO)
    .build();
DocsProject scalarDoc = client.scalarDocs().createProject(params);

System.out.println(scalarDoc);
```

### Get a docs project

Get a single docs project by its slug.

| Direction | Type |
| --- | --- |
| Request | [`ScalarDocRetrieveProjectParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/scalardocs/ScalarDocRetrieveProjectParams.kt) |
| Response | [`DocsProject`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/scalardocs/DocsProject.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.scalardocs.ScalarDocRetrieveProjectParams;
import com.scalar.api.models.scalardocs.DocsProject;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

ScalarDocRetrieveProjectParams params = ScalarDocRetrieveProjectParams.builder()
    .slug("acme-docs")
    .build();
DocsProject scalarDoc = client.scalarDocs().retrieveProject(params);

System.out.println(scalarDoc);
```

### Update a docs project

Update project settings. Set `isPrivate` with `accessGroups` to put the site behind a login.

| Direction | Type |
| --- | --- |
| Request | [`ScalarDocUpdateProjectParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/scalardocs/ScalarDocUpdateProjectParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.scalardocs.ScalarDocUpdateProjectParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

ScalarDocUpdateProjectParams params = ScalarDocUpdateProjectParams.builder()
    .slug("acme-docs")
    .build();
Object scalarDoc = client.scalarDocs().updateProject(params);

System.out.println(scalarDoc);
```

### Delete a docs project

Delete a docs project, its deploys, its publish records and its cached builds.

| Direction | Type |
| --- | --- |
| Request | [`ScalarDocDeleteProjectParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/scalardocs/ScalarDocDeleteProjectParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.scalardocs.ScalarDocDeleteProjectParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

ScalarDocDeleteProjectParams params = ScalarDocDeleteProjectParams.builder()
    .slug("acme-docs")
    .build();
Object scalarDoc = client.scalarDocs().deleteProject(params);

System.out.println(scalarDoc);
```

### Publish a docs project

Start a build and deploy of the tracked branch, of `commitSha`, or of the archive uploaded as `uploadUid`. The returned `publishUid` identifies the publish record.

| Direction | Type |
| --- | --- |
| Request | [`ScalarDocPublishProjectParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/scalardocs/ScalarDocPublishProjectParams.kt) |
| Response | [`ScalarDocPublishProjectResponse`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/scalardocs/ScalarDocPublishProjectResponse.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.scalardocs.ScalarDocPublishProjectParams;
import com.scalar.api.models.scalardocs.ScalarDocPublishProjectResponse;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

ScalarDocPublishProjectParams params = ScalarDocPublishProjectParams.builder()
    .slug("acme-docs")
    .build();
ScalarDocPublishProjectResponse scalarDoc = client.scalarDocs().publishProject(params);

System.out.println(scalarDoc);
```

### Read the site config

Read `scalar.config.json` straight from the project repository, without cloning it. `baseToken` is the compare-and-swap handle for a later write.

| Direction | Type |
| --- | --- |
| Request | [`ScalarDocListProjectConfigParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/scalardocs/ScalarDocListProjectConfigParams.kt) |
| Response | [`ScalarDocListProjectConfigResponse`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/scalardocs/ScalarDocListProjectConfigResponse.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.scalardocs.ScalarDocListProjectConfigParams;
import com.scalar.api.models.scalardocs.ScalarDocListProjectConfigResponse;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

ScalarDocListProjectConfigParams params = ScalarDocListProjectConfigParams.builder()
    .slug("acme-docs")
    .build();
ScalarDocListProjectConfigResponse scalarDoc = client.scalarDocs().listProjectConfig(params);

System.out.println(scalarDoc);
```

### Write the site config

Commit `scalar.config.json` straight to the project repository. Pass the `baseToken` from the read this edit was based on; a conflict means the file moved underneath it.

| Direction | Type |
| --- | --- |
| Request | [`ScalarDocUpdateProjectConfigParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/scalardocs/ScalarDocUpdateProjectConfigParams.kt) |
| Response | [`ScalarDocUpdateProjectConfigResponse`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/scalardocs/ScalarDocUpdateProjectConfigResponse.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.scalardocs.ScalarDocUpdateProjectConfigParams;
import com.scalar.api.models.scalardocs.ScalarDocUpdateProjectConfigResponse;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

ScalarDocUpdateProjectConfigParams params = ScalarDocUpdateProjectConfigParams.builder()
    .slug("acme-docs")
    .content("{\"name\":\"Acme Documentation\"}")
    .build();
ScalarDocUpdateProjectConfigResponse scalarDoc = client.scalarDocs().updateProjectConfig(params);

System.out.println(scalarDoc);
```

### Get the site domains

The domains the project serves on — the Scalar-hosted one and the custom one, when set.

| Direction | Type |
| --- | --- |
| Request | [`ScalarDocListProjectDomainParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/scalardocs/ScalarDocListProjectDomainParams.kt) |
| Response | [`ScalarDocListProjectDomainResponse`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/scalardocs/ScalarDocListProjectDomainResponse.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.scalardocs.ScalarDocListProjectDomainParams;
import com.scalar.api.models.scalardocs.ScalarDocListProjectDomainResponse;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

ScalarDocListProjectDomainParams params = ScalarDocListProjectDomainParams.builder()
    .slug("acme-docs")
    .build();
ScalarDocListProjectDomainResponse scalarDoc = client.scalarDocs().listProjectDomain(params);

System.out.println(scalarDoc);
```

### Check domain DNS

Whether the project custom domain points at Scalar yet. `expected` is the CNAME record to create; `found` is what resolves today. A project with no custom domain reports `verified` with no expected record, because Scalar serves its own subdomain directly.

| Direction | Type |
| --- | --- |
| Request | [`ScalarDocListProjectDomainStatusParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/scalardocs/ScalarDocListProjectDomainStatusParams.kt) |
| Response | [`ScalarDocListProjectDomainStatusResponse`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/scalardocs/ScalarDocListProjectDomainStatusResponse.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.scalardocs.ScalarDocListProjectDomainStatusParams;
import com.scalar.api.models.scalardocs.ScalarDocListProjectDomainStatusResponse;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

ScalarDocListProjectDomainStatusParams params = ScalarDocListProjectDomainStatusParams.builder()
    .slug("acme-docs")
    .build();
ScalarDocListProjectDomainStatusResponse scalarDoc = client.scalarDocs().listProjectDomainStatus(params);

System.out.println(scalarDoc);
```

## `Namespaces`

Namespaces

### List namespaces

Get all namespaces for the current team

| Direction | Type |
| --- | --- |
| Request | [`NamespaceListParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/namespaces/NamespaceListParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.namespaces.NamespaceListParams;
import java.util.List;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

List<String> namespace = client.namespaces().list();

System.out.println(namespace);
```

## `Authentication`

Authentication

### Exchange token

Exchange an API key for an access token.

| Direction | Type |
| --- | --- |
| Request | [`AuthenticationExchangePersonalTokenParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/authentication/AuthenticationExchangePersonalTokenParams.kt) |
| Response | [`AuthenticationExchangePersonalTokenResponse`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/authentication/AuthenticationExchangePersonalTokenResponse.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.authentication.AuthenticationExchangePersonalTokenParams;
import com.scalar.api.models.authentication.AuthenticationExchangePersonalTokenResponse;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

AuthenticationExchangePersonalTokenParams params = AuthenticationExchangePersonalTokenParams.builder()
    .personalToken("scalar_example_personal_token")
    .build();
AuthenticationExchangePersonalTokenResponse authentication = client.authentication().exchangePersonalToken(params);

System.out.println(authentication);
```

### Get current user

Get the authenticated user, including their available teams and theme, and the team and role this token acts with.

| Direction | Type |
| --- | --- |
| Request | [`AuthenticationListCurrentUserParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/authentication/AuthenticationListCurrentUserParams.kt) |
| Response | [`User`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/authentication/User.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.authentication.AuthenticationListCurrentUserParams;
import com.scalar.api.models.authentication.User;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

User authentication = client.authentication().listCurrentUser();

System.out.println(authentication);
```

## `Sdks`

SDKs

### List all SDKs

List the SDKs on the team, a page of 50 at a time unless `limit` says otherwise: send the `nextCursor` of a page as `cursor` to get the next one. `namespace` and `slug` narrow the list to the SDKs that have them. `targets` are the languages its config declares, which the next build builds. `current` (the version label per language a request without a version serves) and each version label’s `languages`, highest label first, are what is served, and can include a language a later config dropped: a version keeps the languages its builds produced. Also returns the `currentVersion` and `latestVersion` tags.

| Direction | Type |
| --- | --- |
| Request | [`SdkListParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/sdks/SdkListParams.kt) |
| Response | [`SdkListResponse`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/sdks/SdkListResponse.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.sdks.SdkListParams;
import com.scalar.api.models.sdks.SdkListResponse;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

SdkListResponse sdk = client.sdks().list();

System.out.println(sdk);
```

### Create an SDK

Create an SDK from an existing API document on the team. Its current version must have content. Send languages or a config declaring targets; omit languages to derive them from config. SDK and target counts must fit the team plan. Config is a JSON string.

| Direction | Type |
| --- | --- |
| Request | [`SdkCreateParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/sdks/SdkCreateParams.kt) |
| Response | [`Uid`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/Uid.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.sdks.SdkCreateParams;
import com.scalar.api.models.Uid;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

SdkCreateParams params = SdkCreateParams.builder()
    .apiUid("UakgbKJ5m9gl0JDMbcJqL")
    .build();
Uid sdk = client.sdks().create(params);

System.out.println(sdk);
```

### Get an SDK

Get a single SDK by its uid. `targets` are the languages its config declares, which the next build builds. `current` (the version label per language a request without a version serves) and each version label’s `languages`, highest label first, are what is served, and can include a language a later config dropped: a version keeps the languages its builds produced. Also returns the `currentVersion` and `latestVersion` tags.

| Direction | Type |
| --- | --- |
| Request | [`SdkRetrieveParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/sdks/SdkRetrieveParams.kt) |
| Response | [`Sdk`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/sdks/Sdk.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.sdks.SdkRetrieveParams;
import com.scalar.api.models.sdks.Sdk;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

SdkRetrieveParams params = SdkRetrieveParams.builder()
    .uid("UakgbKJ5m9gl0JDMbcJqL")
    .build();
Sdk sdk = client.sdks().retrieve(params);

System.out.println(sdk);
```

### Update an SDK

Update SDK metadata, its linked API, or its JSON-string config. Targets using native GitHub delivery need separate repositories; delivery writes each package at the repository root. Sharing a repository across language targets in this SDK and using reserved promote branches are rejected before config saves. A `config` replaces the whole saved one, so send it complete: a language sent without its `destinations`, `promotion` and `publish` is unlinked from its repository, takes the team's policy for production and is no longer published.

| Direction | Type |
| --- | --- |
| Request | [`SdkUpdateParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/sdks/SdkUpdateParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.sdks.SdkUpdateParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

SdkUpdateParams params = SdkUpdateParams.builder()
    .uid("UakgbKJ5m9gl0JDMbcJqL")
    .build();
Object sdk = client.sdks().update(params);

System.out.println(sdk);
```

### Delete an SDK

Delete an SDK and every version it holds.

| Direction | Type |
| --- | --- |
| Request | [`SdkDeleteParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/sdks/SdkDeleteParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.sdks.SdkDeleteParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

SdkDeleteParams params = SdkDeleteParams.builder()
    .uid("UakgbKJ5m9gl0JDMbcJqL")
    .build();
Object sdk = client.sdks().delete(params);

System.out.println(sdk);
```

### Build an SDK

Start a build with the SDK's saved config, or with the `config` sent. Every input is optional: `version` is the version of the linked API description to build (default: its latest version), `customCodeRef` the branch, tag or commit each language merges as custom code (default: each language's `scalar-next` branch), `languages` the languages to build (default: every language the config declares), and `config` a JSON-string config to build once in place of the saved one, without saving it. Git destinations in a sent `config` are ignored: each language keeps the one in the saved config, if any. A language the SDK does not have yet is not built from a sent `config`: add it to the saved config with `updateSdk` first. A successful build of a sent `config` ships like any other: for each language the saved config declares it becomes the version's active build, and unless that language's policy is `manual` (its saved `promotion`, else the team's policy for production) it can also become the current build and sync to the linked repository. An SDK whose config comes from a linked git repository refuses `config` with a 403. The response names the version built and `buildUid`, the build's uid in the SDK's history. A 503 means the custom code could not be read from GitHub and nothing was built; try again.

| Direction | Type |
| --- | --- |
| Request | [`SdkBuildParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/sdks/SdkBuildParams.kt) |
| Response | [`SdkBuildResponse`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/sdks/SdkBuildResponse.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.sdks.SdkBuildParams;
import com.scalar.api.models.sdks.SdkBuildResponse;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

SdkBuildParams params = SdkBuildParams.builder()
    .uid("UakgbKJ5m9gl0JDMbcJqL")
    .build();
SdkBuildResponse sdk = client.sdks().build(params);

System.out.println(sdk);
```

### `Sdks Versions`

SDKs

#### Create an SDK version

Create a version label from a version of the SDK's API document and start its build. The label is the document version, and it becomes `latestVersion` when it is the highest.

| Direction | Type |
| --- | --- |
| Request | [`VersionCreateParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/sdks/versions/VersionCreateParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.sdks.versions.VersionCreateParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

VersionCreateParams params = VersionCreateParams.builder()
    .uid("UakgbKJ5m9gl0JDMbcJqL")
    .version("1.2.0")
    .build();
Object version = client.sdks().versions().create(params);

System.out.println(version);
```

#### Delete an SDK version

Permanently delete one version label of an SDK and its builds. A label that is the current build of any language promoting manually is refused with 409 and nothing is deleted; promote or roll back to another build for that language first. Each other language whose current build was of that label moves to the active build of the highest remaining label that has one for the language, and has no current build when none has; `currentVersion` shows the result. Each language that moved to another build syncs it to its linked repository unless the repository already holds it. When it was `latestVersion`, that tag moves to the highest remaining label holding an active build. An SDK's last version cannot be deleted.

| Direction | Type |
| --- | --- |
| Request | [`VersionDeleteParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/sdks/versions/VersionDeleteParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.sdks.versions.VersionDeleteParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

VersionDeleteParams params = VersionDeleteParams.builder()
    .uid("UakgbKJ5m9gl0JDMbcJqL")
    .version("1.2.0")
    .build();
Object version = client.sdks().versions().delete(params);

System.out.println(version);
```

### `Sdks Repositories`

SDKs

#### Link a repository

Link an existing language target to a GitHub repository accessible through the Scalar GitHub App. Requires team edit permission and a paid SDK automation plan. Native delivery writes at the repository root; use a separate repository for each target. Directory fields are unsupported. Linking can immediately sync the current build under an automatic policy; pass promotion: manual to hold it back. If GitHub access is missing, connect GitHub and grant the App access in Scalar Dashboard before retrying.

| Direction | Type |
| --- | --- |
| Request | [`RepositoryLinkParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/sdks/repositories/RepositoryLinkParams.kt) |
| Response | [`RepositoryLinkResponse`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/sdks/repositories/RepositoryLinkResponse.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.sdks.repositories.RepositoryLinkParams;
import com.scalar.api.models.sdks.repositories.RepositoryLinkResponse;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

RepositoryLinkParams params = RepositoryLinkParams.builder()
    .uid("UakgbKJ5m9gl0JDMbcJqL")
    .language(RepositoryLinkParams.Language.TYPESCRIPT)
    .repositoryId(123456789L)
    .build();
RepositoryLinkResponse repository = client.sdks().repositories().link(params);

System.out.println(repository);
```

#### Unlink a repository

Unlink one language target from its repository.

| Direction | Type |
| --- | --- |
| Request | [`RepositoryUnlinkParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/sdks/repositories/RepositoryUnlinkParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.sdks.repositories.RepositoryUnlinkParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

RepositoryUnlinkParams params = RepositoryUnlinkParams.builder()
    .uid("UakgbKJ5m9gl0JDMbcJqL")
    .language(RepositoryUnlinkParams.Language.TYPESCRIPT)
    .build();
Object repository = client.sdks().repositories().unlink(params);

System.out.println(repository);
```

#### Update publishing settings

Toggle publish-on-merge and the release settings for a linked target.

| Direction | Type |
| --- | --- |
| Request | [`RepositoryUpdatePublishingParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/sdks/repositories/RepositoryUpdatePublishingParams.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.sdks.repositories.RepositoryUpdatePublishingParams;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

RepositoryUpdatePublishingParams params = RepositoryUpdatePublishingParams.builder()
    .uid("UakgbKJ5m9gl0JDMbcJqL")
    .language(RepositoryUpdatePublishingParams.Language.TYPESCRIPT)
    .publishOnMerge(true)
    .build();
Object repository = client.sdks().repositories().updatePublishing(params);

System.out.println(repository);
```

## `Mcp`

### `Mcp Servers`

MCP

#### List all MCP servers

List every MCP server on the team, each with its environments and the version tag a request that names no version gets there.

| Direction | Type |
| --- | --- |
| Request | [`ServerListParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/mcp/servers/ServerListParams.kt) |
| Response | [`List<ServerListResponse>`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/mcp/servers/ServerListResponse.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.mcp.servers.ServerListParams;
import java.util.List;
import com.scalar.api.models.mcp.servers.ServerListResponse;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

List<ServerListResponse> server = client.mcp().servers().list();

System.out.println(server);
```

#### Create an MCP server

Create an MCP server linking the API documents of the named versions and the named docs projects. The server builds from each linked document’s versions, not only the version named.

| Direction | Type |
| --- | --- |
| Request | [`ServerCreateParams`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/mcp/servers/ServerCreateParams.kt) |
| Response | [`ServerCreateResponse`](./scalar-java-core/src/main/kotlin/com/scalar/api/models/mcp/servers/ServerCreateResponse.kt) |

```java
import com.scalar.api.client.ScalarClient;
import com.scalar.api.client.okhttp.ScalarOkHttpClient;
import com.scalar.api.models.mcp.servers.ServerCreateParams;
import com.scalar.api.models.mcp.servers.ServerCreateResponse;

ScalarClient client = ScalarOkHttpClient.builder()
    .bearerAuth(System.getenv("BEARER_AUTH"))
    .build();

ServerCreateParams params = ServerCreateParams.builder()
    .name("Acme MCP")
    .build();
ServerCreateResponse server = client.mcp().servers().create(params);

System.out.println(server);
```
